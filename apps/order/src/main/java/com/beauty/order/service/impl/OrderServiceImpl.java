package com.beauty.order.service.impl;

import com.beauty.common.exception.BizException;
import com.beauty.common.id.SnowflakeIdGenerator;
import com.beauty.order.entity.OrdersDO;
import com.beauty.order.feign.CatalogClient;
import com.beauty.order.feign.InventoryClient;
import com.beauty.order.feign.PaymentClient;
import com.beauty.order.mapper.OrdersMapper;
import com.beauty.order.service.OrderService;
import io.seata.spring.annotation.GlobalTransactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Seata AT 分布式事务主协调者
 * Transaction name = "createBeautyOrder"
 * Chain: order-service → inventory-service(stock deduct) → catalog-service(price check) → payment-service(create payment) → local INSERT
 */
@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired private OrdersMapper ordersMapper;
    @Autowired private InventoryClient inventoryClient;
    @Autowired private CatalogClient catalogClient;
    @Autowired private PaymentClient paymentClient;
    @Autowired private SnowflakeIdGenerator snowflake = new SnowflakeIdGenerator();

    /**
     * 创建美容订单 — Seata AT 全局事务
     *
     * @GlobalTransactional 关键参数:
     *   rollbackFor=Exception.class  — 任何异常都回滚
     *   timeoutMills=30000           — 30 秒超时
     *   name="createBeautyOrder"     — 唯一事务名，Seata 控制台可见
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class, timeoutMills = 30000, name = "createBeautyOrder")
    public OrdersDO createBeautyOrder(CreateOrderDTO dto) {
        log.info("[Seata TX:createBeautyOrder] Start orderid={}", dto.getOrderid());

        // Step 1: 商品价格校验 — 调 catalog-service
        Float verifiedPrice = verifyPriceFromCatalog(dto);

        // Step 2: 库存扣减 — 调 inventory-service (注册 Seata AT 分支事务)
        deductStockFromInventory(dto);

        // Step 3: 创建支付记录 — 调 payment-service (注册 Seata AT 分支事务)
        createPaymentInPayment(dto, verifiedPrice);

        // Step 4: 本地插入订单 — Seata 拦截 SQL 自动写 undo_log
        OrdersDO order = buildOrder(dto, verifiedPrice);
        ordersMapper.insert(order);
        log.info("[Seata TX:createBeautyOrder] Local INSERT order.id={} orderid={}", order.getId(), order.getOrderid());

        // Seata AT 提交 — 所有分支事务一起提交或回滚
        return order;
    }

    private Float verifyPriceFromCatalog(CreateOrderDTO dto) {
        CatalogClient.YongpinResp yongpin = catalogClient.findYongpin(dto.getGoodid()).getData();
        if (yongpin == null) {
            // catalog-service 抛异常 → Seata 全局回滚
            throw BizException.of("美容用品不存在 goodid=" + dto.getGoodid());
        }
        if (yongpin.getKucun() != null && yongpin.getKucun() < dto.getBuynumber()) {
            throw BizException.of("美容用品库存不足");
        }
        return yongpin.getPrice();
    }

    private void deductStockFromInventory(CreateOrderDTO dto) {
        Result<Void> r = inventoryClient.deductStock(dto.getGoodid(), dto.getBuynumber());
        if (r == null || !r.isSuccess()) {
            throw BizException.of("库存扣减失败");
        }
    }

    private void createPaymentInPayment(CreateOrderDTO dto, Float price) {
        PaymentClient.PaymentReq req = new PaymentClient.PaymentReq();
        req.setOrderid(dto.getOrderid());
        req.setPaymethod("member_balance");
        req.setAmount(price * dto.getBuynumber());
        req.setUserid(dto.getUserid());
        Result<PaymentClient.PaymentResp> r = paymentClient.createPayment(req);
        if (r == null || !r.isSuccess()) {
            throw BizException.of("支付记录创建失败");
        }
    }

    private OrdersDO buildOrder(CreateOrderDTO dto, Float price) {
        OrdersDO order = new OrdersDO();
        order.setOrderid(dto.getOrderid());
        order.setTablename(dto.getTablename() != null ? dto.getTablename() : "meirongyongpin");
        order.setUserid(dto.getUserid());
        order.setGoodid(dto.getGoodid());
        order.setGoodname(dto.getGoodname());
        order.setPicture(dto.getPicture());
        order.setBuynumber(dto.getBuynumber());
        order.setPrice(price);
        order.setDiscountprice(dto.getDiscountprice());
        order.setTotal(price * dto.getBuynumber());
        order.setDiscounttotal(dto.getDiscountprice() != null ? dto.getDiscountprice() * dto.getBuynumber() : order.getTotal());
        order.setType(dto.getType() != null ? dto.getType() : 1);
        order.setStatus(OrdersDO.STATUS_PENDING);
        order.setAddress(dto.getAddress());
        order.setTel(dto.getTel());
        order.setConsignee(dto.getConsignee());
        order.setAddtime(LocalDateTime.now());
        return order;
    }

    @Override
    @Transactional
    public OrdersDO findByOrderid(String orderid) {
        return ordersMapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<OrdersDO>()
                        .eq("orderid", orderid)
        );
    }

    @Override
    @Transactional
    public OrdersDO findById(Long id) {
        return ordersMapper.selectById(id);
    }

    @Override
    @Transactional
    public void updateStatus(Long id, String status) {
        OrdersDO o = ordersMapper.selectById(id);
        if (o == null) throw BizException.of("订单不存在");
        o.setStatus(status);
        ordersMapper.updateById(o);
    }
}
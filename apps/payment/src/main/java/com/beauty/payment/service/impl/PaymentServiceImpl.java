package com.beauty.payment.service.impl;

import com.beauty.common.exception.BizException;
import com.beauty.payment.entity.PaymentRecordDO;
import com.beauty.payment.mapper.PaymentRecordMapper;
import com.beauty.payment.service.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * payment-service Seata AT 参与者
 * @Transactional + seata-spring-boot-starter → 自动注册 Seata AT 分支事务 + 写 undo_log
 * 模拟 Alipay / WeChat 支付，实际对接 SDK 时替换 createPayment 内部实现
 */
@Slf4j
@Service
public class PaymentServiceImpl implements PaymentService {

    public static final String STATUS_PENDING = "pending";
    public static final String STATUS_SUCCESS = "success";
    public static final String STATUS_FAILED  = "failed";
    public static final String STATUS_REFUNDED = "refunded";

    private static final String[] VALID_METHODS = {"alipay", "wechat", "member_balance"};

    @Autowired private PaymentRecordMapper mapper;

    @Override
    @Transactional  // Seata AT 分支事务 — 写入 undo_log
    public PaymentRecordDO createPayment(PaymentRecordDO p) {
        log.info("[Seata Branch: Payment] createPayment orderid={}", p.getOrderid());

        if (p.getOrderid() == null || p.getOrderid().isBlank()) {
            throw BizException.of("订单号不能为空");
        }
        if (p.getAmount() == null || p.getAmount() <= 0) {
            throw BizException.of("支付金额必须 > 0");
        }
        if (p.getPaymethod() == null || p.getPaymethod().isBlank()) {
            throw BizException.of("支付方式不能为空");
        }

        // 幂等检查
        long exist = mapper.selectCount(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<PaymentRecordDO>()
                        .eq("orderid", p.getOrderid())
        );
        if (exist > 0) {
            throw BizException.of("该订单已创建支付记录 orderid=" + p.getOrderid());
        }

        // Mock 第三方支付 — 实际对接 Alipay/WeChat SDK 时在此替换
        // 模拟成功率 99.9%
        p.setStatus(STATUS_SUCCESS);  // Mock 直接成功，生产改为异步回调
        p.setTransactionNo("MOCK-" + System.currentTimeMillis());
        p.setAddtime(LocalDateTime.now());
        mapper.insert(p);
        return p;
    }

    @Override
    @Transactional
    public PaymentRecordDO refund(String orderid) {
        PaymentRecordDO p = mapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<PaymentRecordDO>()
                        .eq("orderid", orderid)
        );
        if (p == null) throw BizException.of("支付记录不存在 orderid=" + orderid);
        if (!STATUS_SUCCESS.equals(p.getStatus())) {
            throw BizException.of("订单当前状态不可退款 status=" + p.getStatus());
        }
        p.setStatus(STATUS_REFUNDED);
        mapper.updateById(p);
        return p;
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentRecordDO findByOrderid(String orderid) {
        return mapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<PaymentRecordDO>()
                        .eq("orderid", orderid)
        );
    }
}
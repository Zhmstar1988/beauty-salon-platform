package com.beauty.inventory.service.impl;

import com.beauty.common.exception.BizException;
import com.beauty.inventory.entity.KucunxinxiDO;
import com.beauty.inventory.mapper.KucunxinxiMapper;
import com.beauty.inventory.service.InventoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * inventory-service Seata AT 参与者
 * @Transactional + seata-spring-boot-starter → 自动注册 Seata AT 分支事务
 * 扣减 SQL 原子性: WHERE kucunyuliang >= qty 防超卖
 */
@Service
public class InventoryServiceImpl implements InventoryService {

    private static final Logger log = LoggerFactory.getLogger(InventoryServiceImpl.class);

    @Autowired private KucunxinxiMapper mapper;
    @Autowired private StringRedisTemplate redis;

    @Override
    @Transactional  // 参与 Seata AT 全局事务的分支事务
    public void deductStock(Long id, int qty) {
        log.info("[Seata Branch: Inventory] deductStock id={} qty={}", id, qty);
        if (qty <= 0) throw BizException.of("扣减数量必须 > 0");

        // 1. 先查 Redis 缓存 — 热点快速路径
        String key = "inventory:stock:" + id;
        String cached = redis.opsForValue().get(key);
        if (cached != null) {
            int stock = Integer.parseInt(cached);
            if (stock < qty) throw BizException.of("库存不足 Redis id=" + id + " stock=" + stock);
        }

        // 2. DB 原子扣减 (WHERE kucunyuliang >= qty 防超卖)
        int rows = mapper.deductStock(id, qty);
        if (rows == 0) {
            KucunxinxiDO k = mapper.selectById(id);
            int actual = (k != null && k.getKucunyuliang() != null) ? k.getKucunyuliang() : 0;
            throw BizException.of("库存不足 id=" + id + " stock=" + actual);
        }

        // 3. 更新 Redis 缓存 (短暂不一致 OK)
        redis.opsForValue().decrement(key, qty);
    }

    @Override
    @Transactional
    public void addStock(Long id, int qty) {
        if (qty <= 0) throw BizException.of("增加数量必须 > 0");
        mapper.addStock(id, qty);
        String key = "inventory:stock:" + id;
        redis.opsForValue().increment(key, qty);
    }

    @Override
    @Transactional(readOnly = true)
    public KucunxinxiDO findById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    @Transactional
    public KucunxinxiDO save(KucunxinxiDO k) {
        if (k.getKucunyuliang() == null || k.getKucunyuliang() < 0) {
            throw BizException.of("库存余量不能为负");
        }
        if (k.getMeirongpinming() == null || k.getMeirongpinming().isBlank()) {
            throw BizException.of("美容品名不能为空");
        }
        if (k.getId() == null) {
            k.setAddtime(LocalDateTime.now());
            k.setTongjishijian(LocalDateTime.now());
            mapper.insert(k);
        } else {
            mapper.updateById(k);
        }
        // 写后更新缓存
        redis.opsForValue().set("inventory:stock:" + k.getId(), String.valueOf(k.getKucunyuliang()));
        return k;
    }
}
# 08 - 分布式事务 (Seata AT)

## @GlobalTransactional 签名
```java
@GlobalTransactional(rollbackFor = Exception.class, timeoutMills = 30000, name = "createBeautyOrder")
```

## 事务链: createBeautyOrder

```
order-service (Coordinator)
  │
  ├─→ inventory-service (Branch)  — deductStock()       @Transactional
  │      INSERT undo_log + UPDATE kucunxinxi SET kucunyuliang=kucunyuliang-qty WHERE kucunyuliang>=qty
  │
  ├─→ catalog-service   (Branch)  — findYongpin()      @Transactional(readOnly)
  │      SELECT price (校验价格, 只读分支参与全局锁)
  │
  ├─→ payment-service   (Branch)  — createPayment()    @Transactional
  │      INSERT undo_log + INSERT payment_record
  │
  └─→ order-service      (Local)  — mapper.insert()    @Transactional
         INSERT undo_log + INSERT orders
```

## 参与条件 (所有 AT 参与者必须满足)
1. seata-spring-boot-starter 依赖
2. data-source-proxy.enabled: true
3. 业务方法有 @Transactional
4. 表有主键
5. undo_log 表

## 四问题处理
| 问题 | 处理 |
|------|------|
| 空回滚 | Seata AT 自动记录 |
| 悬挂 | Seata 自动处理 |
| 幂等 | Seata 自动 + 业务订单号唯一 |
| TCC 扩展 | 当前仅用 AT, 需强一致性时升级 |
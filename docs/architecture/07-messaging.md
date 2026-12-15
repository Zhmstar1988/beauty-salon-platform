# 07 - 消息架构 (RocketMQ)

## Topic 清单

| Topic | 用途 | Producer | Consumer |
|-------|------|----------|----------|
| order-created | 订单创建事件 | order-service | notification-service / reporting |
| order-status-changed | 订单状态变更 | order-service | notification-service |
| inventory-deducted | 库存扣减 | inventory-service | recommendation |
| payment-success | 支付成功 | payment-service | order-service / reporting |
| beauty-event-dead | DLQ | - | ops-service |

## 延迟消息
- 订单超时取消: 30 分钟延迟消息 (level 4)

## DLQ 兜底
消费 3 次失败自动进 `%DLQ%` Topic, ops-service 监听人工处理
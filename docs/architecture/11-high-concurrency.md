# 11 - 高并发架构 (10 万 QPS 5 层优化)

## 层 1: 客户端
- CDN 静态资源缓存
- 浏览器 HTTP/2 + 长连接

## 层 2: 网关 (Spring Cloud Gateway 响应式)
- RateLimitFilter Sliding Window (auth/login QPS=10, 普通=60)
- Sentinel 熔断
- ReactiveStringRedisTemplate

## 层 3: 服务端
- Nacos 实例注册 + 负载均衡
- Sentinel fallback
- Redisson 分布式锁

## 层 4: 缓存 (Redis Cluster 6)
- 热点数据 Caffeine 本地缓存
- ZSet 实时热度排行
- Lua 原子库存扣减

## 层 5: 数据库
- MySQL 主从读写分离
- ShardingSphere 分库分表
- Seata AT undo_log + 全局锁
- ClickHouse OLAP 聚合旁路

## 关键链路
下单 (Seata AT) → 库存 Lua → 价格校验 → 支付 Mock → 订单 INSERT
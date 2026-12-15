# 06 - 缓存架构

## 三级缓存
1. Caffeine (进程内, 热点会员偏好)
2. Redis Cluster (分布式)
3. DB (回源)

## Redis Key 设计
- inventory:stock:{id} → 库存余量
- beauty:catalog:xg:{id} → 美容项目详情 (TTL 1h)
- beauty:catalog:yp:{id} → 美容用品详情 (TTL 1h)
- beauty:user:preference:{userId} → 会员偏好
- beauty:hot:xiangmu → 实时热度 ZSet
- rate_limit:{ip}:{path}:{yyyyMMddHHmm} → 限流计数器
- seata:global_lock:{xid} → Seata 全局锁 (框架自动)

## Lua 原子脚本
```lua
-- 库存扣减: 避免并发超卖
local stock = tonumber(redis.call("GET", KEYS[1]) or 0)
if stock < tonumber(ARGV[1]) then return -1 end
redis.call("DECRBY", KEYS[1], ARGV[1])
return stock - ARGV[1]
```

## 缓存问题治理
- 穿透: 布隆过滤器 + 空值短 TTL
- 击穿: mutex key + value 永不过期 + 后台刷新
- 雪崩: 随机过期时间 + 限流 + 熔断
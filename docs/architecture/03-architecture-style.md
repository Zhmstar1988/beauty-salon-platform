# 03 - 架构风格与 ADR

## 决策表

| 决策 | 选择 | 理由 |
|------|------|------|
| 网关 | Spring Cloud Gateway (响应式) | Boot 3 原生支持, ReactiveStringRedisTemplate 限流 |
| 认证 | JWT (JJWT 0.12.x) | 无状态, Gateway 统一校验, 支持多角色 |
| 分布式事务 | Seata AT (自动 undo_log) | 对业务零侵入, 本地 SQL 即可 |
| 消息 | RocketMQ 5.2.0 | 高吞吐 + 延迟消息 + DLQ |
| 缓存 | Redis Cluster 6 + Caffeine 多级 | 热点数据 Caffeine, 分布式 Redis |
| 分库分表 | ShardingSphere 5.5.1 | catalog 4库4表, order 4库16表 |
| 搜索 | Elasticsearch 8 + IK | 美容项目全文检索 |
| OLAP | ClickHouse MergeTree | 销量/业绩宽表 + Excel 导出 |

## ADR 001: Seata AT 作为唯一分布式事务模式
- **决策**: 全局采用 Seata AT (自动 undo_log)
- **原因**: 业务 SQL 无需修改, 与 Spring Boot 3 / MyBatis-Plus 3.5.x 集成良好
- **后果**: 所有参与者表必须有主键 + undo_log 表

## ADR 002: JJWT 0.12.x (非 jose-ong)
- **决策**: io.jsonwebtoken:jjwt-api:0.12.6 trio
- **原因**: jose-ong 9.37.3 artifact 在 Maven Central 不存在; Nimbusds 过重
- **API**: `Jwts.parser().verifyWith(key).build().parseSignedClaims(jwt)`

## ADR 003: Gateway 响应式必须用 ReactiveStringRedisTemplate
- **决策**: Gateway 禁止使用 Blocking 版 RedisTemplate
- **原因**: 响应式环境下 Blocking 调用会导致线程阻塞, 高并发下 OOM
- **后果**: 所有 Redis 交互返回 Mono/Flux

## ADR 004: Gateway filter 顺序
- **JwtAuthFilter**: order=-100 (最先鉴权)
- **RateLimitFilter**: order=-90 (鉴权后限流)
- **StripPrefix / Sentinel**: order=0 默认
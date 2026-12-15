# 01 - 架构总览

## 原始单体 vs 12 微服务平台

| 维度 | 原始单体 (springbootsw863) | 分布式微服务平台 |
|------|---------------------------|----------------|
| 架构 | 单体 Spring Boot | 12 微服务 + Spring Cloud Alibaba |
| 技术栈 | Boot 2 + MyBatis-Plus 2.x | Boot 3.2.5 + MyBatis-Plus 3.5.5 + Nacos + Sentinel + Seata AT + RocketMQ + Redisson 3.27.2 |
| 数据 | 单 MySQL 库 | MySQL 主从 + ShardingSphere + Redis Cluster 6 + ClickHouse + ES8 |
| 事务 | 本地事务 | Seata AT 分布式事务 + @GlobalTransactional(name="createBeautyOrder") |
| 网关 | 无 | Spring Cloud Gateway 响应式 + JWT (JJWT 0.12.x) + 限流 |
| 部署 | jar 单机 | Docker + K8s + Helm + Istio + ArgoCD + Jenkins + GitHub Actions |

## 技术栈

| 类别 | 组件 | 版本 |
|------|------|------|
| 运行时 | Java | 17 |
| 框架 | Spring Boot | 3.2.5 |
| 框架 | Spring Cloud | 2023.0.1 |
| 网关 | Spring Cloud Gateway | 响应式 + JwtAuthFilter(order=-100) + RateLimitFilter(order=-90) |
| 注册/配置中心 | Nacos | 2.3.2 |
| 熔断限流 | Sentinel | 1.8.6 |
| 分布式事务 | Seata | 2.0.0 (AT 模式) |
| 消息队列 | RocketMQ | 5.2.0 |
| 缓存 | Redis Cluster + Redisson | 7 + 3.27.2 |
| 数据库 | MySQL 主从 | 8.0 |
| 分布式数据库 | ShardingSphere | 5.5.1 |
| 搜索 | Elasticsearch | 8.13.0 |
| OLAP | ClickHouse | 23.8 |
| API 文档 | Knife4j OpenAPI3 | 4.4.0 |
| 认证 | JJWT | 0.12.6 (io.jsonwebtoken 三模块) |
| ORM | MyBatis-Plus | 3.5.5 (com.baomidou.mybatisplus.annotation.TableName) |
| 连接池 | Druid Boot 3 | 1.2.23 (druid-spring-boot-3-starter) |
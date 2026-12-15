# 05 - 数据库架构

## MySQL 主从
- master (3306): 写入 + Seata undo_log
- slave  (3307): 只读查询

## ShardingSphere 分片

| 服务 | 分片规则 |
|------|---------|
| catalog-service | meirongxiangmu 按 id % 4 → 4 库 4 表 |
| order-service | orders 按 id % 16 → 4 库 16 表 |
| inventory-service | kucunxinxi → 2 库 8 表 |

## Redis Cluster 6
- 3 master + 3 slave
- Key 模式: inventory:stock:{id}, rate_limit:{ip}:{path}:{minute}
- Lua 原子脚本: 库存并发扣减

## ClickHouse
- MergeTree 宽表: 销量/业绩按日期分区
- 聚合 Cron: 日/周/月 Excel 导出 (MinIO)

## Seata undo_log
每个参与 AT 模式的服务都有独立 undo_log 表:
- order-service (协调者): V2__undo_log.sql
- inventory-service: V2__undo_log.sql
- payment-service: V2__undo_log.sql

RPO = 1 秒 (Seata AT 同步提交), RTO < 30 秒 (熔断降级)
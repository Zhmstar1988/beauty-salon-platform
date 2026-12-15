# 02 - 微服务拆分 & 限界上下文

## 12 服务清单

| # | 服务 | 端口 | 限界上下文 | 核心表 |
|---|------|------|-----------|--------|
| 1 | gateway | 8080 | 网关层 (响应式) | 无 |
| 2 | auth | 8081 | 认证授权 | token, users |
| 3 | user | 8082 | 用户域 | putongyonghu, huiyuan, meirongbuwei, address |
| 4 | staff | 8083 | 员工域 | jishi, qiantai |
| 5 | catalog | 8084 | 商品域 (4库4表 ShardingSphere) | meirongxiangmu, meirongyongpin |
| 6 | inventory | 8085 | 库存域 (2库8表) | kucunxinxi |
| 7 | order | 8086 | 订单域 (Seata AT 主协调者, 4库16表) | orders, yonghuyuyuexinxi, huiyuanyuyuexinxi, cart, storeup |
| 8 | payment | 8087 | 支付域 | payment_record |
| 9 | recommendation | 8088 | 推荐域 | (ES + Redis) |
| 10 | notification | 8089 | 通知域 (RocketMQ + WebSocket) | (RocketMQ Topic + WS) |
| 11 | reporting | 8090 | 报表域 (ClickHouse) | (ClickHouse MergeTree) |
| 12 | ops | 8091 | 运维域 | (无 DB) |

## 统一语言 (Ubiquitous Language)

| 术语 | 含义 |
|------|------|
| Huiyuan | 会员 — 美容项目消费者 |
| Jishi | 技师 — 美容服务提供者 |
| Qiantai | 前台 — 接待/收银 |
| Meirongxiangmu | 美容项目 (服务) |
| Meirongyongpin | 美容用品 (商品) |
| Kucunxinxi | 库存信息 |
| Orders | 订单 (Seata 主协调者) |
| Putongyonghu | 普通用户 |
| Meirongbuwei | 美容部位 (分类) |
| Yonghuyuyuexinxi | 普通用户预约 |
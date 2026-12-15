# 04 - 数据建模

## ER 关系 (简化)

```
huiyuan ──┐
          ├── orders ──── payment_record
putongyonghu ┘       │
                      ├── kucunxinxi (库存扣减,原子SQL: WHERE kucunyuliang>=qty)
                      └── meirongxiangmu / meirongyongpin (价格校验)

jishi ── meirongxiangmu (技师负责的项目)
qiantai ── 业绩统计 (qiantainianyuejitongji / qiantaiyueyejitongji)
```

## 原始 pinyin 表名 → 服务归属

| 表名 (原始) | 服务 | 迁移方式 |
|-------------|------|---------|
| huiyuan | user | V1__init.sql |
| putongyonghu | user | V1__init.sql |
| jishi | staff | V1__init.sql |
| qiantai | staff | V1__init.sql |
| meirongxiangmu | catalog | V1__init.sql |
| meirongyongpin | catalog | V1__init.sql |
| kucunxinxi | inventory | V1__init.sql |
| orders | order | V1__init.sql |
| yonghuyuyuexinxi | order | V1__init.sql |
| cart | order | V1__init.sql |
| payment_record | payment | V1__init.sql |
| token | auth | V1__init.sql |
| undo_log | Seata 协调者(order) | V2__undo_log.sql |

## 所有 DO 必须使用原始 pinyin 表名
```java
@TableName("huiyuan")  // ✅ CORRECT
@TableName("member")   // ❌ WRONG — 不能改成英文！
```

## CQRS
- 写模型: 各服务 MyBatis-Plus CRUD
- 读模型: Elasticsearch 美容项目 IK 分词 + ClickHouse 聚合宽表
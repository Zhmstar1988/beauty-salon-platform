# E2E 测试 (REST Assured)

```
Given gateway:8080 已启动
When POST /api/auth/login account=会员1 password=123456
Then 200 + token in body
When POST /api/order/Order/create with bearer token
Then 200 + order + payment_record + kucunxinxi 全部变更
And Seata global_commit 日志可查
```
# 验收标准

- [ ] 12 微服务全部启动 + 健康检查 OK
- [ ] Seata AT 端到端: 下单 → 扣库存 → 建支付 (三表原子)
- [ ] 扣库存异常 → 订单全局回滚
- [ ] Gateway JWT 白名单通过, 非白名单拒绝
- [ ] Gateway 限流: login QPS=10, 普通=60
- [ ] Redis down → 限流降级不影响业务
- [ ] K8s HPA min 3 / max 50 生效
- [ ] Istio STRICT mTLS
- [ ] 混沌测试 Pod kill → 10 秒内恢复
- [ ] 压测 10 万 QPS P99 < 500ms
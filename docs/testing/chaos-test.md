# 混沌测试 (Chaos Mesh)

- Pod kill (Seata 参与者宕机 → 验证全局回滚)
- CPU bomb 50% 负载 (验证 Sentinel 熔断)
- 网络分区 (验证超时 + 降级)
- Redis down (验证限流 graceful degradation)
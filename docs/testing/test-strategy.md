# 测试策略

| 层级 | 工具 | 覆盖率目标 |
|------|------|-----------|
| 单元测试 | JUnit 5 + Mockito | 70% |
| 集成测试 | Testcontainers + MySQL + Redis | 50% |
| Seata AT 专项 | testcontainers seata-server | 核心链路 100% |
| 契约测试 | Spring Cloud Contract | Feign 接口 |
| E2E | REST Assured | 关键业务流 |
| 混沌测试 | Chaos Mesh | Pod kill / CPU bomb |
| 压测 | Gatling | 10 万 QPS |
| 安全 | Trivy + OWASP Dependency Check | 无高危漏洞 |
| 验收 | 手动 + selenium | 产品验收 |
# 12 - 高可用架构

## SLA: 99.95% (年停机 < 4.38 小时)

## AZ 部署
- K8s 跨 AZ (3 zone)
- HPA: min 3 / max 50

## PDB + preStop
```yaml
apiVersion: policy/v1
kind: PodDisruptionBudget
spec:
  minAvailable: 20%
```

## 熔断矩阵
| 调用方 | 被调方 | 熔断策略 | 降级 |
|--------|--------|---------|------|
| gateway | 所有服务 | Sentinel 慢调用比例 | 静态 HTML |
| order-service | inventory | Sentinel 异常比例 | Redis 缓存 |
| order-service | catalog | Sentinel 异常比例 | 本地价格缓存 |
| order-service | payment | Seata AT 回滚 | 全局回滚 |

## Seata AT 自动容错
- Coordinator 超时: 自动回滚所有已提交分支
- 参与者宕机: Coordinator 重试 + 回滚
- undo_log 损坏: 告警 + 人工介入

## 回滚演练
scripts/deploy-local.ps1 一键停服
ops-service /api/ops/emergency-shutdown 紧急停服
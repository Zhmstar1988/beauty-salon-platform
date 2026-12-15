# 09 - 框架总览

## 项目框架
```
beauty-salon-platform/
├── pom.xml                      # 根 pom (Boot 3.2.5 + 全部验证依赖)
├── platform/
│   ├── common-core/             # Result, BizException, SnowflakeIdGenerator
│   └── common-starter/          # 所有服务可直接依赖
├── apps/
│   ├── gateway/                 # Spring Cloud Gateway 响应式
│   ├── auth/ user/ staff/       # 三大角色 + JWT
│   ├── catalog/ inventory/      # 商品 + 库存
│   ├── order/ payment/          # Seata AT 核心链路
│   ├── recommendation/          # ES + Redis
│   ├── notification/            # RocketMQ + WebSocket
│   ├── reporting/ ops/          # ClickHouse + 运维
├── infra/docker/                # docker-compose.yml + Dockerfile.gateway
├── infra/nacos/shared-configs/  # 8 个 shared yaml
├── deploy/helm/                 # Helm v2 chart + 3 环境 values
├── deploy/argocd/               # ArgoCD Application
├── ci/                          # Jenkinsfile + 4 GitHub Actions
├── scripts/                     # deploy-local / smoke / helm-install / k8s-apply
├── db/                          # schema-init.sql + 各服务 Flyway
├── docs/                        # architecture(12) + deployment + testing(9) + api/openapi.yaml
└── legacy/                      # 原始单体备份
```
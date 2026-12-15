# 部署指南

## 本地快速启动

```powershell
# 1. 启动中间件 (Nacos/Sentinel/Seata/RocketMQ/Redis Cluster/MySQL/ES/MinIO)
cd infra/docker
docker compose up -d

# 2. Maven 构建
cd ../..
mvn -B -ntp clean package -DskipTests

# 3. 一键启动 12 服务
powershell scripts/deploy-local.ps1

# 4. 冒烟测试
powershell scripts/smoke.ps1
```

## K8s + Helm

```powershell
# Dev
powershell scripts/helm-install.ps1 -Env dev

# Prod (HPA + Istio STRICT mTLS)
powershell scripts/helm-install.ps1 -Env prod
```

## ArgoCD GitOps
```bash
kubectl apply -f deploy/argocd/beauty-platform.yaml
```

## CI/CD
- Jenkins: Jenkinsfile (SonarQube → Test → Build → Push → Deploy)
- GitHub Actions: ci.yml / cd.yml / security.yml / loadtest.yml

## 故障排查
| 症状 | 排查 |
|------|------|
| Seata AT 不生效 | 检查 seata-spring-boot-starter 依赖 + data-source-proxy.enabled + undo_log |
| Gateway 限流无效 | 确认用 ReactiveStringRedisTemplate (非 Blocking) |
| JJWT 编译失败 | 确认 io.jsonwebtoken:jjwt-api:0.12.6 三模块 (非 jose-ong) |
| MyBatis-Plus @TableName 告警 | 改包 com.baomidou.mybatisplus.annotation (非 .annotations) |
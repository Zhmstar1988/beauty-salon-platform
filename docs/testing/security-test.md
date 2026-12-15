# 安全测试

- Trivy 镜像扫描 (CI security.yml)
- OWASP Dependency Check (jenkins pipeline)
- JWT 密钥强度 (≥ 32 bytes)
- 密码 MD5+salt
- SQL 注入防御 (Druid 防火墙 + 参数化)
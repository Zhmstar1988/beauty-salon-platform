# 10 - 安全架构

## JWT 认证 (JJWT 0.12.x)
- 算法: HMAC-SHA256 (32+ bytes key)
- Claims: sub=userId, role, username, exp
- Gateway 统一校验, 白名单放行 (login/register/captcha)
- 下游 header 注入: X-User-Id, X-User-Role

## 角色
- huiyuan (会员) / jishi (技师) / qiantai (前台) / admin (管理员)

## 风控 5 次锁 30 分钟
```
auth-service 登录失败 → Redis INCR login:fail:{account}
≥ 5 次 → SETEX login:lock:{account} 1800 "locked" → 登录拒绝
```

## RBAC
- Gateway Sentinel 流控规则 per role
- 服务内 @PreAuthorize 注解

## 数据库安全
- Druid SQL 防火墙
- 密码 MD5 + salt 存储
# 冒烟测试
$services = @(
    @{name="gateway"; url="http://localhost:8080/actuator/health"},
    @{name="auth";    url="http://localhost:8081/actuator/health"},
    @{name="user";    url="http://localhost:8082/actuator/health"},
    @{name="staff";   url="http://localhost:8083/actuator/health"},
    @{name="catalog"; url="http://localhost:8084/actuator/health"},
    @{name="inventory"; url="http://localhost:8085/actuator/health"},
    @{name="order";   url="http://localhost:8086/actuator/health"},
    @{name="payment"; url="http://localhost:8087/actuator/health"}
)
foreach ($s in $services) {
    try {
        $r = Invoke-WebRequest -Uri $s.url -TimeoutSec 3 -UseBasicParsing
        Write-Host "  [OK] $($s.name) ($($r.StatusCode))" -ForegroundColor Green
    } catch {
        Write-Host "  [FAIL] $($s.name)" -ForegroundColor Red
    }
}

# Seata AT 端到端冒烟
Write-Host "`nSeata AT 端到端冒烟 (创建订单 → 扣库存 → 建支付)..."
$body = '{ "userid": 1, "goodid": 51, "goodname": "美容用品1", "buynumber": 1, "type": 1, "consignee": "张三" }'
try {
    $r = Invoke-WebRequest -Uri "http://localhost:8080/api/order/Order/create" -Method POST -ContentType "application/json" -Body $body -UseBasicParsing
    Write-Host "  [OK] 分布式事务订单创建成功" -ForegroundColor Green
} catch {
    Write-Host "  [FAIL] 分布式事务订单创建失败: $_" -ForegroundColor Red
}
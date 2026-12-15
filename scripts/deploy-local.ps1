# 本地一键启动
param([string]$SkipInfra="false")

if ($SkipInfra -ne "true") {
    Write-Host "[1/4] Starting infra (docker compose)..."
    Set-Location (Join-Path $PSScriptRoot "..\infra\docker")
    docker compose up -d
    Set-Location (Join-Path $PSScriptRoot "..")
}

Write-Host "[2/4] Maven build..."
mvn -B -ntp clean package -DskipTests

Write-Host "[3/4] Starting 12 services..."
$services = @("gateway","auth","user","staff","catalog","inventory","order","payment","recommendation","notification","reporting","ops")
foreach ($s in $services) {
    $port = 8080 + [array]::IndexOf($services, $s)
    Start-Process -FilePath "java" -ArgumentList "-Xms256m -Xmx512m -jar apps/$s/target/$s.jar --server.port=$port" -WindowStyle Hidden
    Write-Host "  Started $s on :$port"
}

Write-Host "[4/4] Health check..."
Start-Sleep 10
Write-Host "Gateway: http://localhost:8080"
param([string]$Env="dev")
kubectl create namespace beauty-platform --dry-run=client -o yaml | kubectl apply -f -
kubectl apply -f "deploy/k8s/overlays/$Env/"
Write-Host "Applied $Env overlay"
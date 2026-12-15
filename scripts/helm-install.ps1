param([string]$Env="dev")
$chart = "deploy/helm/beauty-platform"
helm repo add bitnami https://charts.bitnami.com/bitnami 2>$null
helm install beauty-platform $chart --namespace beauty-platform --create-namespace --values "$chart/values/$Env.yaml"
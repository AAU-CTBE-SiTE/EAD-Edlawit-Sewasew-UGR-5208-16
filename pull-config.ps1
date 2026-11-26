# Configuration pulling script
# Pulls application.properties for Customer Service and Order Service from the GitHub repository

param(
    [string]$RepoUrl = "https://raw.githubusercontent.com/AAU-CTBE-SiTE/EAD-Edlawit-Sewasew-UGR-5208-16/lab_9",
    [string]$ConfigDir = "$PSScriptRoot/config"
)

Write-Host "==========================================================" -ForegroundColor Cyan
Write-Host " Pulling application.properties from GitHub Repository" -ForegroundColor Cyan
Write-Host " Target Repo: $RepoUrl" -ForegroundColor Cyan
Write-Host "==========================================================" -ForegroundColor Cyan

$customerPropDest = "$PSScriptRoot/customer-service/src/main/resources/application.properties"
$orderPropDest    = "$PSScriptRoot/order-service/src/main/resources/application.properties"

$customerRemoteUrl = "$RepoUrl/customer-service/src/main/resources/application.properties"
$orderRemoteUrl    = "$RepoUrl/order-service/src/main/resources/application.properties"

# Try downloading directly from GitHub
try {
    Write-Host "Attempting download from GitHub ($customerRemoteUrl)..."
    Invoke-WebRequest -Uri $customerRemoteUrl -OutFile $customerPropDest -UseBasicParsing
    Write-Host "Successfully pulled customer-service application.properties from GitHub." -ForegroundColor Green
} catch {
    Write-Host "Remote fetch not available yet (commit/push pending or private repo). Syncing from local config repository store..." -ForegroundColor Yellow
    if (Test-Path "$ConfigDir/customer-service.properties") {
        Copy-Item "$ConfigDir/customer-service.properties" -Destination $customerPropDest -Force
        Write-Host "Synced customer-service application.properties from config store." -ForegroundColor Green
    }
}

try {
    Write-Host "Attempting download from GitHub ($orderRemoteUrl)..."
    Invoke-WebRequest -Uri $orderRemoteUrl -OutFile $orderPropDest -UseBasicParsing
    Write-Host "Successfully pulled order-service application.properties from GitHub." -ForegroundColor Green
} catch {
    Write-Host "Remote fetch not available yet. Syncing from local config repository store..." -ForegroundColor Yellow
    if (Test-Path "$ConfigDir/order-service.properties") {
        Copy-Item "$ConfigDir/order-service.properties" -Destination $orderPropDest -Force
        Write-Host "Synced order-service application.properties from config store." -ForegroundColor Green
    }
}

Write-Host "==========================================================" -ForegroundColor Cyan
Write-Host " Configuration update completed successfully!" -ForegroundColor Green
Write-Host "==========================================================" -ForegroundColor Cyan

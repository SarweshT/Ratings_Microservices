# Start all microservices (run from project root)
# Ensure PostgreSQL (port 5433), MongoDB (27017) are running and hoteldb/ratingdb exist

$ErrorActionPreference = "Stop"
$root = $PSScriptRoot

Write-Host "Building project..." -ForegroundColor Cyan
Set-Location $root
mvn clean install -DskipTests -q
if ($LASTEXITCODE -ne 0) { exit 1 }

$services = @(
    @{ Name = "Service Registry (Eureka)"; Dir = "service-registry"; Port = 8084 },
    @{ Name = "Config Server"; Dir = "config-server"; Port = 8888 },
    @{ Name = "Hotel Service"; Dir = "hotel-service"; Port = 8083 },
    @{ Name = "Rating Service"; Dir = "rating-service"; Port = 8082 },
    @{ Name = "User Service"; Dir = "user-service"; Port = 8081 },
    @{ Name = "API Gateway"; Dir = "api-gateway"; Port = 8085 }
)

Write-Host "`nStarting services (each in a new window)..." -ForegroundColor Cyan
foreach ($svc in $services) {
    Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$root\$($svc.Dir)'; Write-Host 'Starting $($svc.Name) on port $($svc.Port)...' -ForegroundColor Yellow; mvn spring-boot:run"
    Start-Sleep -Seconds 3
}

Write-Host "`nAll services launched. Wait ~1-2 min for full startup." -ForegroundColor Green
Write-Host "  Eureka:    http://localhost:8084" -ForegroundColor Gray
Write-Host "  API GW:    http://localhost:8085" -ForegroundColor Gray
Write-Host "  Test:      POST http://localhost:8085/users" -ForegroundColor Gray

$eureka = Start-Process -FilePath "mvn" -ArgumentList "spring-boot:run" -WorkingDirectory "d:\micro\ÉtudedecasClientsSynchrones\eureka-server" -PassThru -NoNewWindow
Write-Host "Started Eureka (PID: $($eureka.Id)). Waiting 20s..."
Start-Sleep -Seconds 20

$voiture = Start-Process -FilePath "mvn" -ArgumentList "spring-boot:run" -WorkingDirectory "d:\micro\ÉtudedecasClientsSynchrones\service-voiture" -PassThru -NoNewWindow
Write-Host "Started Service Voiture (PID: $($voiture.Id))"

$client = Start-Process -FilePath "mvn" -ArgumentList "spring-boot:run" -WorkingDirectory "d:\micro\ÉtudedecasClientsSynchrones\service-client" -PassThru -NoNewWindow
Write-Host "Started Service Client (PID: $($client.Id))"

Write-Host "All services started. Press Enter to stop..."
Read-Host
Stop-Process -Id $client.Id -Force
Stop-Process -Id $voiture.Id -Force
Stop-Process -Id $eureka.Id -Force
Write-Host "Services stopped."

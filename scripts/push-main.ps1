param(
  [string]$RemoteUrl = "https://github.com/its-satendr/attendance-management-system.git"
)

$ErrorActionPreference = "Stop"

if (git show-ref --verify --quiet refs/heads/main) {
  git checkout main | Out-Host
} else {
  git checkout -b main | Out-Host
}

if (git remote | Select-String -SimpleMatch "origin") {
  git remote set-url origin $RemoteUrl | Out-Host
} else {
  git remote add origin $RemoteUrl | Out-Host
}

git add -A | Out-Host

git commit -m "Initial project import" -m "Includes Spring Boot attendance system and dashboard date-range validation." | Out-Host

git push -u origin main | Out-Host


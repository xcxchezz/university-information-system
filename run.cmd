@echo off
setlocal DisableDelayedExpansion
cd /d "%~dp0" || exit /b 1
chcp 65001 >nul
powershell.exe -NoProfile -Command ^
  "$bins = @();" ^
  "if ($env:JAVA_HOME) { $bins += Join-Path ($env:JAVA_HOME.Trim([char]34)) 'bin' };" ^
  "$bins += @(Get-Command javac.exe -All -ErrorAction SilentlyContinue | ForEach-Object { $_.DirectoryName });" ^
  "$roots = @((Join-Path $env:USERPROFILE '.jdks'));" ^
  "foreach ($vendor in 'Java','Eclipse Adoptium','Microsoft','Amazon Corretto','BellSoft','Zulu') { $roots += Join-Path $env:ProgramFiles $vendor };" ^
  "$bins += @(Get-ChildItem -LiteralPath $roots -Directory -ErrorAction SilentlyContinue | ForEach-Object { Join-Path $_.FullName 'bin' });" ^
  "foreach ($bin in ($bins | Select-Object -Unique)) {" ^
  "  $compiler = Join-Path $bin 'javac.exe'; $runtime = Join-Path $bin 'java.exe';" ^
  "  if (!(Test-Path -LiteralPath $compiler) -or !(Test-Path -LiteralPath $runtime)) { continue };" ^
  "  $version = (& $compiler -version 2>&1 | Out-String);" ^
  "  if ($version -notmatch 'javac\s+(\d+)') { continue }; if ([int]$Matches[1] -lt 21) { continue };" ^
  "  Write-Host 'Using' $compiler ($version.Trim());" ^
  "  $sources = @(Get-ChildItem -Path 'src/main/java/uis/*.java','src/test/java/uis/*.java' | ForEach-Object { $_.FullName });" ^
  "  & $compiler --release 21 -encoding UTF-8 -d out @sources; if ($LASTEXITCODE -ne 0) { exit 1 };" ^
  "  Write-Host 'Build OK';" ^
  "  & $runtime -cp out uis.Checks; if ($LASTEXITCODE -ne 0) { exit 1 };" ^
  "  & $runtime -cp out uis.ConsoleChecks; if ($LASTEXITCODE -ne 0) { exit 1 };" ^
  "  & $runtime -cp out uis.Main; exit $LASTEXITCODE" ^
  "}; Write-Host 'JDK 21+ not found. Set JAVA_HOME to the JDK folder.'; exit 1"
exit /b %errorlevel%

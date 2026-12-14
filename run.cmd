@echo off
setlocal
cd /d "%~dp0"
chcp 65001 >nul
set "JDKBIN="
if defined JAVA_HOME call :probe "%JAVA_HOME%\bin"
for /f "delims=" %%F in ('where javac.exe 2^>nul') do call :probe "%%~dpF."
for %%R in ("%USERPROFILE%\.jdks" "%ProgramFiles%\Java" "%ProgramFiles%\Eclipse Adoptium" "%ProgramFiles%\Microsoft" "%ProgramFiles%\Amazon Corretto" "%ProgramFiles%\BellSoft" "%ProgramFiles%\Zulu") do (
    for /d %%D in ("%%~R\*") do call :probe "%%~fD\bin"
)
if not defined JDKBIN (
    echo JDK 21+ not found. Set JAVA_HOME to the JDK folder and retry.
    exit /b 1
)
echo Using "%JDKBIN%"
if not exist out mkdir out
"%JDKBIN%\javac.exe" --release 21 -encoding UTF-8 -d out src\main\java\uis\*.java src\test\java\uis\*.java || exit /b 1
echo Build OK
"%JDKBIN%\java.exe" -cp out uis.Checks || exit /b 1
"%JDKBIN%\java.exe" -cp out uis.Main
exit /b %errorlevel%

:probe
if defined JDKBIN exit /b 0
if not exist "%~1\javac.exe" exit /b 0
if not exist "%~1\java.exe" exit /b 0
set "PATH_SAVED=%PATH%"
set "PATH=%~1;%PATH%"
for /f "tokens=2 delims= ." %%V in ('javac.exe -version 2^>^&1') do (
    if %%V GEQ 21 set "JDKBIN=%~1"
)
set "PATH=%PATH_SAVED%"
exit /b 0

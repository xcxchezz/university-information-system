@echo off
cd /d "%~dp0"
chcp 65001 >nul
if not exist out mkdir out
javac -encoding UTF-8 -d out src\main\java\uis\*.java src\test\java\uis\*.java || exit /b 1
echo Build OK
java -cp out uis.Checks || exit /b 1
java -cp out uis.Main

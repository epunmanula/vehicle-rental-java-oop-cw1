@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -cp "lib/*" -d out src/shared/*.java src/admin/*.java src/customer/*.java test/*.java || (pause & exit /b 1)
java -cp "out;lib/*" customer.CustomerMain

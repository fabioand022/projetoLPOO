@echo off
cd /d "%~dp0"
call build.bat
if exist bin-test rmdir /s /q bin-test
mkdir bin-test
dir /s /b test\*.java > tests.txt
javac -cp bin -d bin-test @tests.txt
del tests.txt
java -cp bin;bin-test EngineTests
java -cp bin;bin-test FuzzTests

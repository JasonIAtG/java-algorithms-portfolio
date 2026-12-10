@echo off
title TIRA Coders Application

cd /d "%~dp0"

echo Starting TIRA Coders...

if not exist "out" mkdir out

dir /s /b src\main\java\*.java > sources.txt

javac -cp "json-20240303.jar" -d out @sources.txt

if errorlevel 1 (
    echo.
    echo Compilation failed. Check the error messages above.
    pause
    exit /b 1
)

if exist "src\main\resources" (
    xcopy "src\main\resources\*" "out\" /E /I /Y >nul
)

java -cp "out;json-20240303.jar" oy.interact.tira.TIRACodersApp

pause
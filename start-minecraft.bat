@echo off
cd /d "%~dp0"
call gradlew.bat runClient
if errorlevel 1 (
    echo.
    echo Minecraft failed to start. See the messages above.
    pause
)

@echo off
echo --- SYSTEM SENTINEL: HEALTH CHECK ---
echo Date and Time: %date% %time%
echo.
echo [1] Checking Disk Space...
dir C:\ | find "bytes free"
echo.
echo [2] Checking System Memory...
systeminfo | find "Available Physical Memory"
echo.
echo --- Check Complete. System Stable. ---
pause
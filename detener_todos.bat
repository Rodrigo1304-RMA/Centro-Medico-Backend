@echo off
chcp 65001 >nul
echo Deteniendo todos los microservicios...
taskkill /F /IM java.exe >nul 2>&1
echo Todos los microservicios han sido detenidos.
pause

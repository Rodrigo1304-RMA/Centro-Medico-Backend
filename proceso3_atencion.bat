@echo off
chcp 65001 >nul
set OPTS=-Xms32m -Xmx96m -XX:MaxMetaspaceSize=64m -XX:+UseSerialGC -Xss256k

echo [1/4] Iniciando EurekaServer y ApiGateway...
call :lanzar EurekaServer
timeout /t 12 /nobreak >nul
call :lanzar ApiGateway
timeout /t 5 /nobreak >nul

echo [2/4] Iniciando micros base (Atencion, Receta y Analisis)...
for %%d in (MicroMedico MicroCita MicroHistoriaMedica MicroAtencionMedica MicroMedicamento MicroTipoAnalisis MicroDetalleReceta MicroDetalleAnalisis) do (
    call :lanzar %%d
)
timeout /t 8 /nobreak >nul

echo [3/4] Iniciando sub-compuestos (Receta y Analisis)...
for %%d in (MicroCompReceta MicroCompAnalisis) do (
    call :lanzar %%d
)
timeout /t 6 /nobreak >nul

echo [4/4] Iniciando MicroCompAtencion...
call :lanzar MicroCompAtencion

echo Proceso 3 (Atencion Medica) iniciado.
goto :eof

:lanzar
for %%f in ("%~1\target\*.jar") do (
    start "%~1" java %OPTS% -jar "%%f"
    goto :eof
)
goto :eof

@echo off
chcp 65001 >nul
set OPTS=-Xms32m -Xmx96m -XX:MaxMetaspaceSize=64m -XX:+UseSerialGC -Xss256k

echo [1/3] Iniciando EurekaServer...
call :lanzar EurekaServer
timeout /t 12 /nobreak >nul

echo [2/3] Iniciando ApiGateway y micros base de Historia...
for %%d in (ApiGateway MicroEnfermera MicroPaciente MicroCita MicroAtencionMedica MicroHistoriaMedica) do (
    call :lanzar %%d
)
timeout /t 8 /nobreak >nul

echo [3/3] Iniciando MicroCompHistoria...
call :lanzar MicroCompHistoria

echo Proceso 4 (Historia Clinica) iniciado.
goto :eof

:lanzar
for %%f in ("%~1\target\*.jar") do (
    start "%~1" java %OPTS% -jar "%%f"
    goto :eof
)
goto :eof

@echo off
chcp 65001 >nul
set OPTS=-Xms32m -Xmx96m -XX:MaxMetaspaceSize=64m -XX:+UseSerialGC -Xss256k

echo [1/4] Iniciando EurekaServer y ApiGateway...
call :lanzar EurekaServer
timeout /t 12 /nobreak >nul
call :lanzar ApiGateway
timeout /t 5 /nobreak >nul

echo [2/4] Iniciando micros base (Parte 1)...
for %%d in (MicroEmpleado MicroEnfermera MicroMedico MicroPaciente MicroHorario MicroFranja MicroCita) do (
    call :lanzar %%d
)
timeout /t 8 /nobreak >nul

echo [3/4] Iniciando micros base (Parte 2)...
for %%d in (MicroAtencionMedica MicroCarrito MicroHistoriaMedica MicroMedicamento MicroTipoAnalisis MicroDetalleReceta MicroDetalleAnalisis) do (
    call :lanzar %%d
)
timeout /t 8 /nobreak >nul

echo [4/4] Iniciando micros compuestos...
for %%d in (MicroCompHorario MicroCompCitaMedica MicroCompAtencion MicroCompReceta MicroCompAnalisis MicroCompHistoria) do (
    call :lanzar %%d
)

echo Todos los 22 microservicios han sido lanzados.
goto :eof

:lanzar
for %%f in ("%~1\target\*.jar") do (
    start "%~1" java %OPTS% -jar "%%f"
    goto :eof
)
goto :eof

@echo off
chcp 65001 >nul
echo ===================================================
echo   COMPILANDO LOS 22 MICROSERVICIOS
echo ===================================================

for %%d in (
    EurekaServer ApiGateway MicroAtencionMedica MicroCarrito MicroCita
    MicroCompAnalisis MicroCompAtencion MicroCompCitaMedica MicroCompHistoria
    MicroCompHorario MicroCompReceta MicroDetalleAnalisis MicroDetalleReceta
    MicroEmpleado MicroEnfermera MicroFranja MicroHistoriaMedica MicroHorario
    MicroMedicamento MicroMedico MicroPaciente MicroTipoAnalisis
) do (
    echo [Compilando] %%d...
    pushd "%%d"
    call mvn package -DskipTests -q
    popd
)

echo.
echo ===================================================
echo   COMPILACION FINALIZADA
echo ===================================================
pause

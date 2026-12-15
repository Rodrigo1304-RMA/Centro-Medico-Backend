package CentroMedico.MicroCompAtencion;

public class Salida {
    private String fechaCreacion;
    private String horaCreacion;
    private AtencionMedica atencion;
    private Medico medico;
    private HistoriaMedica paciente;
    private CitaMedica cita;
    private Receta receta;
    private Analisis analisis;

    public Salida() {
    }

    public Salida(String fechaCreacion, String horaCreacion, AtencionMedica atencion, Medico medico, HistoriaMedica paciente, CitaMedica cita, Receta receta, Analisis analisis) {
        this.fechaCreacion = fechaCreacion;
        this.horaCreacion = horaCreacion;
        this.atencion = atencion;
        this.medico = medico;
        this.paciente = paciente;
        this.cita = cita;
        this.receta = receta;
        this.analisis = analisis;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getHoraCreacion() {
        return horaCreacion;
    }

    public void setHoraCreacion(String horaCreacion) {
        this.horaCreacion = horaCreacion;
    }

    public AtencionMedica getAtencion() {
        return atencion;
    }

    public void setAtencion(AtencionMedica atencion) {
        this.atencion = atencion;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public HistoriaMedica getPaciente() {
        return paciente;
    }

    public void setPaciente(HistoriaMedica paciente) {
        this.paciente = paciente;
    }

    public CitaMedica getCita() {
        return cita;
    }

    public void setCita(CitaMedica cita) {
        this.cita = cita;
    }

    public Receta getReceta() {
        return receta;
    }

    public void setReceta(Receta receta) {
        this.receta = receta;
    }

    public Analisis getAnalisis() {
        return analisis;
    }

    public void setAnalisis(Analisis analisis) {
        this.analisis = analisis;
    }
    
}

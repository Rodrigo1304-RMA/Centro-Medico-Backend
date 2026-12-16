package CentroMedico.MicroCompAtencion;

public class AtencionMedica {
    
    private Long idAtencion;
    private String fec;
    private String diagnostico;
    private String tratamiento;
    private String dni;

    public AtencionMedica() {
    }

    public AtencionMedica(Long idAtencion, String fec, String diagnostico, String tratamiento, String dni) {
        this.idAtencion = idAtencion;
        this.fec = fec;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.dni = dni;
    }

    public AtencionMedica(String fec, String diagnostico, String tratamiento, String dni) {
        this.fec = fec;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.dni = dni;
    }
    

    public Long getIdAtencion() {
        return idAtencion;
    }

    public void setIdAtencion(Long idAtencion) {
        this.idAtencion = idAtencion;
    }

    public String getFec() {
        return fec;
    }

    public void setFec(String fec) {
        this.fec = fec;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }
    
    public String getDni() {
        return dni;
    }
    
    public void setDni(String dni) {
        this.dni = dni;
    }
}
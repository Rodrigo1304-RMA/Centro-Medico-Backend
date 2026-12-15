package CentroMedico.MicroCompAtencion;

public class Entrada {
    private Long idCita;
    private Long idMedico;
    private String pass;
    private String dniPaciente;
    private String diagnostico;
    private String tratamiento;
    private boolean comReceta;
    private boolean comAnalisis;

    public Entrada() {
    }

    public Entrada(Long idCita, Long idMedico, String pass, String dniPaciente, String diagnostico, String tratamiento, boolean comReceta, boolean comAnalisis) {
        this.idCita = idCita;
        this.idMedico = idMedico;
        this.pass = pass;
        this.dniPaciente = dniPaciente;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.comReceta = comReceta;
        this.comAnalisis = comAnalisis;
    }

    public Long getIdCita() {
        return idCita;
    }

    public void setIdCita(Long idCita) {
        this.idCita = idCita;
    }

    public Long getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(Long idMedico) {
        this.idMedico = idMedico;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getDniPaciente() {
        return dniPaciente;
    }

    public void setDniPaciente(String dniPaciente) {
        this.dniPaciente = dniPaciente;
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

    public boolean isComReceta() {
        return comReceta;
    }

    public void setComReceta(boolean comReceta) {
        this.comReceta = comReceta;
    }

    public boolean isComAnalisis() {
        return comAnalisis;
    }

    public void setComAnalisis(boolean comAnalisis) {
        this.comAnalisis = comAnalisis;
    }
    
}

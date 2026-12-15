package CentroMedico.MicroCompAtencion;

public class EntradaMedico {
    private Long idMedico;
    private String pass;

    public EntradaMedico() {
    }

    public EntradaMedico(Long idMedico, String pass) {
        this.idMedico = idMedico;
        this.pass = pass;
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
    
}

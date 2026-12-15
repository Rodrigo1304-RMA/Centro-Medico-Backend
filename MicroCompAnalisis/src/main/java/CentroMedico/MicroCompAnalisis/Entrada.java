package CentroMedico.MicroCompAnalisis;

public class Entrada {
    private Long idTipo;
    private String ind;

    public Entrada() {
    }

    public Entrada(Long idTipo, String ind) {
        this.idTipo = idTipo;
        this.ind = ind;
    }

    public Long getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(Long idTipo) {
        this.idTipo = idTipo;
    }

    public String getInd() {
        return ind;
    }

    public void setInd(String ind) {
        this.ind = ind;
    }
}


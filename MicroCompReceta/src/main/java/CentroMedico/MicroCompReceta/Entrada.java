package CentroMedico.MicroCompReceta;

public class Entrada {
    private Long idMed;
    private int can;
    private String frec;
    private String dur;

    public Entrada() {
    }

    public Entrada(Long idMed, int can, String frec, String dur) {
        this.idMed = idMed;
        this.can = can;
        this.frec = frec;
        this.dur = dur;
    }

    public Long getIdMed() {
        return idMed;
    }

    public void setIdMed(Long idMed) {
        this.idMed = idMed;
    }

    public int getCan() {
        return can;
    }

    public void setCan(int can) {
        this.can = can;
    }

    public String getFrec() {
        return frec;
    }

    public void setFrec(String frec) {
        this.frec = frec;
    }

    public String getDur() {
        return dur;
    }

    public void setDur(String dur) {
        this.dur = dur;
    }
    
}

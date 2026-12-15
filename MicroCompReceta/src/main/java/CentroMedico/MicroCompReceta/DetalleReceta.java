package CentroMedico.MicroCompReceta;

public class DetalleReceta {
   
    private Long idLin;
    private String nomMedicamento;
    private double pre;
    private int can;
    private String frecuencia;
    private String duracion;

    public DetalleReceta() {
    }

    public DetalleReceta(Long idLin, String nomMedicamento, double pre, int can, String frecuencia, String duracion) {
        this.idLin = idLin;
        this.nomMedicamento = nomMedicamento;
        this.pre = pre;
        this.can = can;
        this.frecuencia = frecuencia;
        this.duracion = duracion;
    }

    public DetalleReceta(String nomMedicamento, double pre, int can, String frecuencia, String duracion) {
        this.nomMedicamento = nomMedicamento;
        this.pre = pre;
        this.can = can;
        this.frecuencia = frecuencia;
        this.duracion = duracion;
    }
    

    public Long getIdLin() {
        return idLin;
    }

    public void setIdLin(Long idLin) {
        this.idLin = idLin;
    }

    public String getNomMedicamento() {
        return nomMedicamento;
    }

    public void setNomMedicamento(String nomMedicamento) {
        this.nomMedicamento = nomMedicamento;
    }

    public double getPre() {
        return pre;
    }

    public void setPre(double pre) {
        this.pre = pre;
    }

    public int getCan() {
        return can;
    }

    public void setCan(int can) {
        this.can = can;
    }

    public String getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(String frecuencia) {
        this.frecuencia = frecuencia;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }
    public double getImporte() {
    return pre*can;
    } 
  
}  
    
   
    
    

    
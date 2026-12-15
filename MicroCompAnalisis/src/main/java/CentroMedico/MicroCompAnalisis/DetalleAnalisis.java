package CentroMedico.MicroCompAnalisis;

public class DetalleAnalisis {
    
    private Long idLin;
    private String nomAnalisis;
    private double pre;
    private String indicaciones;

    public DetalleAnalisis() {
    }

    public DetalleAnalisis(Long idLin, String nomAnalisis, double pre, String indicaciones) {
        this.idLin = idLin;
        this.nomAnalisis = nomAnalisis;
        this.pre = pre;
        this.indicaciones = indicaciones;
    }

    public DetalleAnalisis(String nomAnalisis, double pre, String indicaciones) {
        this.nomAnalisis = nomAnalisis;
        this.pre = pre;
        this.indicaciones = indicaciones;
    }
    

    public Long getIdLin() {
        return idLin;
    }

    public void setIdLin(Long idLin) {
        this.idLin = idLin;
    }

    public String getNomAnalisis() {
        return nomAnalisis;
    }

    public void setNomAnalisis(String nomAnalisis) {
        this.nomAnalisis = nomAnalisis;
    }

    public double getPre() {
        return pre;
    }

    public void setPre(double pre) {
        this.pre = pre;
    }

    public String getIndicaciones() {
        return indicaciones;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }
    public double getImporte() {
    return pre;
    } 
   
}

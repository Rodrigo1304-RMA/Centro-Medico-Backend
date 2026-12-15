package CentroMedico.MicroCompAtencion;

import java.util.List;

public class Analisis {
    private List<DetalleAnalisis> cest;
    private double tot;

    public Analisis() {
        
    }

    public Analisis(List<DetalleAnalisis> cest, double tot) {
        this.cest = cest;
        this.tot = tot;
    }

    public List<DetalleAnalisis> getCest() {
        return cest;
    }

    public void setCest(List<DetalleAnalisis> cest) {
        this.cest = cest;
    }

    public double getTot() {
        return tot;
    }

    public void setTot(double tot) {
        this.tot = tot;
    }  
}
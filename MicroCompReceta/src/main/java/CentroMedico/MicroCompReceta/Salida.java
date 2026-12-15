package CentroMedico.MicroCompReceta;

import java.util.List;

public class Salida {
    private List<DetalleReceta> cest;
    private double tot;

    public Salida() {
    }

    public Salida(List<DetalleReceta> cest, double tot) {
        this.cest = cest;
        this.tot = tot;
    }

    public List<DetalleReceta> getCest() {
        return cest;
    }

    public void setCest(List<DetalleReceta> cest) {
        this.cest = cest;
    }

    public double getTot() {
        return tot;
    }

    public void setTot(double tot) {
        this.tot = tot;
    }   
}

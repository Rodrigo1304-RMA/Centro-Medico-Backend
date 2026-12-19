package CentroMedico.MicroCompAnalisis;

import java.util.List;

public class Salida {
    private List<DetalleAnalisis> cest;
    private double tot;

    public Salida() {
    }

    public Salida(List<DetalleAnalisis> cest, double tot) {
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

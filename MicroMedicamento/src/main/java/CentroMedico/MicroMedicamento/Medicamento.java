package CentroMedico.MicroMedicamento;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Medicamento {
    @Id
    @GeneratedValue
    private Long idMed;
    private String nom;
    private double pre;
    private int stock;

    public Medicamento() {
    }

    public Medicamento(Long idMed, String nom, double pre, int stock) {
        this.idMed = idMed;
        this.nom = nom;
        this.pre = pre;
        this.stock = stock;
    }

    public Long getIdMed() {
        return idMed;
    }

    public void setIdMed(Long idMed) {
        this.idMed = idMed;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPre() {
        return pre;
    }

    public void setPre(double pre) {
        this.pre = pre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    
    
}

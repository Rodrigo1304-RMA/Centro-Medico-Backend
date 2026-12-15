package CentroMedico.MicroTipoAnalisis;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class TipoAnalisis {
    @Id
    @GeneratedValue
    private Long idTipo;
    private String nom;
    private double pre;

    public TipoAnalisis() {
    }

    public TipoAnalisis(Long idTipo, String nom, double pre) {
        this.idTipo = idTipo;
        this.nom = nom;
        this.pre = pre;
    }

    public Long getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(Long idTipo) {
        this.idTipo = idTipo;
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
    
   
    
}

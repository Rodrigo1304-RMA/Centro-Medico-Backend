package CentroMedico.MicroEnfermera;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Enfermera {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEnfermera;
    private String nombre;

    public Enfermera() {
    }

    public Enfermera(Long idEnfermera, String nombre) {
        this.idEnfermera = idEnfermera;
        this.nombre = nombre;
    }

    public Enfermera(String nombre) {
        this.nombre = nombre;
    }

    public Long getIdEnfermera() {
        return idEnfermera;
    }

    public void setIdEnfermera(Long idEnfermera) {
        this.idEnfermera = idEnfermera;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

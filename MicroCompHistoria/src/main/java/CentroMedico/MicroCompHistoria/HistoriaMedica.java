package CentroMedico.MicroCompHistoria;

import java.util.Date;

public class HistoriaMedica {
    private Long idHistoria;
    private String dni;
    private String nom;
    private String fecNacimiento;
    private Date fechaCreacion;

    public HistoriaMedica() {
    }

    public HistoriaMedica(String dni, String nom, String fecNacimiento, Date fechaCreacion) {
        this.dni = dni;
        this.nom = nom;
        this.fecNacimiento = fecNacimiento;
        this.fechaCreacion = fechaCreacion;
    }

    public Long getIdHistoria() {
        return idHistoria;
    }

    public void setIdHistoria(Long idHistoria) {
        this.idHistoria = idHistoria;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getFecNacimiento() {
        return fecNacimiento;
    }

    public void setFecNacimiento(String fecNacimiento) {
        this.fecNacimiento = fecNacimiento;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}

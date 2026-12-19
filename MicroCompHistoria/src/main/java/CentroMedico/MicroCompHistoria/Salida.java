package CentroMedico.MicroCompHistoria;

import java.util.List;

public class Salida {
    private Long idHistoria;
    private String fechaCreacion;
    private Paciente paciente;
    private Enfermera enfermera;
    private List<CitaMedica> citas;
    private List<AtencionMedica> atencion;
    private double total;

    public Salida() {
    }

    public Long getIdHistoria() {
        return idHistoria;
    }

    public void setIdHistoria(Long idHistoria) {
        this.idHistoria = idHistoria;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Enfermera getEnfermera() {
        return enfermera;
    }

    public void setEnfermera(Enfermera enfermera) {
        this.enfermera = enfermera;
    }

    public List<CitaMedica> getCitas() {
        return citas;
    }

    public void setCitas(List<CitaMedica> citas) {
        this.citas = citas;
    }

    public List<AtencionMedica> getAtencion() {
        return atencion;
    }

    public void setAtencion(List<AtencionMedica> atencion) {
        this.atencion = atencion;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}

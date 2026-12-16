package CentroMedico.MicroCompHistoria;

import java.util.List;

public class Salida {
    private Long idHistoria;
    private Paciente paciente;
    private List<AtencionMedica> atencion;
    private Enfermera enfermera;
    private String fechaCreacion;

    public Salida() {
    }

    public Long getIdHistoria() {
        return idHistoria;
    }

    public void setIdHistoria(Long idHistoria) {
        this.idHistoria = idHistoria;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public List<AtencionMedica> getAtencion() {
        return atencion;
    }

    public void setAtencion(List<AtencionMedica> atencion) {
        this.atencion = atencion;
    }

    public Enfermera getEnfermera() {
        return enfermera;
    }

    public void setEnfermera(Enfermera enfermera) {
        this.enfermera = enfermera;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}

package CentroMedico.MicroAtencion;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {
    @Autowired
    private Repositorio r;

    public AtencionMedica buscar(Long idAtencion) {
        return r.findById(idAtencion).orElse(null);
    }

    public AtencionMedica grabar(AtencionMedica c) {
        c.setIdAtencion(null);
        return r.save(c);
    }

    public void eliminar(Long idAtencion) {
        r.deleteById(idAtencion);
    }

    public List<AtencionMedica> listar() {
        return r.findAll();
    }

    public AtencionMedica actualizar(Long idAtencion, AtencionMedica c) {
        return r.findById(idAtencion).map(x -> {
            x.setFec(c.getFec());
            x.setDiagnostico(c.getDiagnostico());
            x.setTratamiento(c.getTratamiento());
            return r.save(x);
        }).orElse(null);
    }
    
    public List<AtencionMedica> listarPorPaciente(String dni) {
        return r.findByDni(dni);
    }
}

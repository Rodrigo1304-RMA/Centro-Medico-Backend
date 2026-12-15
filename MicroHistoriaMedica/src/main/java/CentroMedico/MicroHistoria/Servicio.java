package CentroMedico.MicroHistoria;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {
    @Autowired
    private Repositorio r;
    
    public HistoriaMedica buscarPorDni(String dni) {
        return r.findByDni(dni).orElse(null);
    }
    public HistoriaMedica grabar(HistoriaMedica h) {
        return r.save(h);
    }
    public void eliminar(Long idHistoria) {
        r.deleteById(idHistoria);
    }
    public HistoriaMedica buscar(Long idHistoria) {
        return r.findById(idHistoria).orElse(null);
    }
    public List<HistoriaMedica> listar() {
        return r.findAll();
    }
    public HistoriaMedica actualizar(Long idHistoria, HistoriaMedica h) {
        return r.findById(idHistoria).map(x -> {
            x.setDni(h.getDni());
            x.setNom(h.getNom());
            x.setFecNacimiento(h.getFecNacimiento());
            return r.save(x);
        }).orElse(null);
    }
}

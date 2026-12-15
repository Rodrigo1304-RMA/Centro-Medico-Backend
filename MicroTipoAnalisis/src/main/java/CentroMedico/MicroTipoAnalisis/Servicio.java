package CentroMedico.MicroTipoAnalisis;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {
    @Autowired
    private Repositorio r;
    
    public TipoAnalisis grabar(TipoAnalisis m){
        return r.save(m);
    }
    public void eliminar(Long idTipo){
        r.deleteById(idTipo);
    }
    public TipoAnalisis buscar(Long idTipo){
        return r.findById(idTipo).orElse(null);
    }
    public List<TipoAnalisis> listar() {
        return r.findAll();
    }
    public TipoAnalisis actualizar(Long idTipo, TipoAnalisis a) {
        return r.findById(idTipo).map(x -> {
            x.setNom(a.getNom());
            x.setPre(a.getPre());
            return r.save(x);
        }).orElse(null);
    }
}

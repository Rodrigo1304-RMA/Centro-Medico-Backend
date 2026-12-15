package CentroMedico.MicroMedicamento;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {
    @Autowired
    private Repositorio r;
    
    public Medicamento grabar(Medicamento m){
        return r.save(m);
    }
    public void eliminar(Long idMed){
        r.deleteById(idMed);
    }
    public Medicamento buscar(Long idMed){
        return r.findById(idMed).orElse(null);
    }
    public List<Medicamento> listar() {
        return r.findAll();
    }
    public Medicamento actualizar(Long idMed, Medicamento m) {
        return r.findById(idMed).map(x -> {
            x.setNom(m.getNom());
            x.setPre(m.getPre());
            x.setStock(m.getStock());
            return r.save(x);
        }).orElse(null);
    }
}

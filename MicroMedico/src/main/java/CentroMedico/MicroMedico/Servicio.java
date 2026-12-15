package CentroMedico.MicroMedico;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio r;

    public void grabar(Medico m) {
        r.save(m);
    }

    public Medico buscar(Long idMed) {
        return r.findById(idMed).orElse(null);
    }

    public List<Medico> listar() {
        return r.findAll();
    }
    
    public Medico validar(Entrada e) {
        if (e == null || e.getIdMedico() == null || e.getPass() == null) {
            return null;
        }
        Medico m = r.findById(e.getIdMedico()).orElse(null);
        if (m != null && m.getPas() != null && m.getPas().equals(e.getPass())) {
            return m;
        }
        return null;
    }
}
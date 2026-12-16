package CentroMedico.MicroEnfermera;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio r;

    public Enfermera grabar(Enfermera e) {
        return r.save(e);
    }

    public Enfermera validar(Long idEnfermera) {
        return r.findById(idEnfermera).orElse(null);
    }

    public List<Enfermera> listar() {
        return r.findAll();
    }
}

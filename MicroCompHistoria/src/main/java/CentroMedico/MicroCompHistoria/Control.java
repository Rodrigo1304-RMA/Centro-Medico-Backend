package CentroMedico.MicroCompHistoria;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/comphistoria")
public class Control {

    @Autowired
    private Servicio s;

    @GetMapping("/validarEnfermera/{id}")
    public Enfermera validarEnfermera(@PathVariable Long id) {
        return s.validarEnfermera(id);
    }

    @GetMapping("/buscarPaciente/{dni}")
    public Paciente buscarPaciente(@PathVariable String dni) {
        return s.buscarPaciente(dni);
    }

    @GetMapping("/listarAtenciones/{dni}")
    public List<AtencionMedica> listarAtenciones(@PathVariable String dni) {
        return s.listarAtencionesMedicas(dni);
    }

    @PostMapping("/grabar")
    public Salida grabarHistoria(@RequestBody Entrada e) {
        return s.grabarHistoria(e);
    }
}

package CentroMedico.MicroEnfermera;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/enfermera")
public class Control {

    @Autowired
    private Servicio s;

    @PostMapping("/grabar")
    public Enfermera grabar(@RequestBody Enfermera e) {
        return s.grabar(e);
    }

    @GetMapping("/validar/{id}")
    public Enfermera validar(@PathVariable Long id) {
        return s.validar(id);
    }

    @GetMapping("/listar")
    public List<Enfermera> listar() {
        return s.listar();
    }
}
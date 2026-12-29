package CentroMedico.MicroCompAtencion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/compAtencion")
public class Control {

    @Autowired
    private Servicio s;

    @GetMapping("/buscarCita/{idCita}")
    public CitaMedica buscarCita(@PathVariable Long idCita) {
        return s.buscarCita(idCita);
    }

    @GetMapping("/buscarHistoria/{dni}")
    public HistoriaMedica buscarHistoria(@PathVariable String dni) {
        return s.buscarHistoria(dni);
    }

    @PostMapping("/grabarAtencion")
    public Salida grabarAtencion(@RequestBody Entrada e) {
        return s.grabarAtencion(e);
    }

    @GetMapping("/verAtencion")
    public Salida verAtencion(
            @RequestParam(required = false) Long idAtencion,
            @RequestParam(required = false) Long idMedico,
            @RequestParam(required = false) String dniPaciente,
            @RequestParam(required = false) Long idCita) {
        return s.verAtencion(idAtencion, idMedico, dniPaciente, idCita);
    }
}
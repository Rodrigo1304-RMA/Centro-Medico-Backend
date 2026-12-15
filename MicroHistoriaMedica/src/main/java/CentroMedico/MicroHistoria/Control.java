package CentroMedico.MicroHistoria;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/historiamedica")
public class Control {
    @Autowired
    private Servicio servicio;

    @GetMapping("/buscar/dni/{dni}")
    public HistoriaMedica buscarPorDni(@PathVariable String dni) {
        return servicio.buscarPorDni(dni);
    }
    @GetMapping("/buscar/{idHistoria}")
    public HistoriaMedica buscar(@PathVariable Long idHistoria) {
        return servicio.buscar(idHistoria);
    }
    @GetMapping("/listar")
    public List<HistoriaMedica> listar() {
        return servicio.listar();
    }
    @PostMapping("/grabar")
    public HistoriaMedica grabar(@RequestBody HistoriaMedica h) {
        return servicio.grabar(h);
    }
    @PutMapping("/actualizar/{idHistoria}")
    public HistoriaMedica actualizar(@PathVariable Long idHistoria, @RequestBody HistoriaMedica h) {
        return servicio.actualizar(idHistoria, h);
    }
    @DeleteMapping("/eliminar/{idHistoria}")
    public void eliminar(@PathVariable Long idHistoria) {
        servicio.eliminar(idHistoria);
    }
}

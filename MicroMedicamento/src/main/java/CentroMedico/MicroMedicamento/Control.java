package CentroMedico.MicroMedicamento;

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
@RequestMapping("/medicamento")
public class Control {
    @Autowired
    private Servicio s;
    @PostMapping("/grabar")
    public Medicamento grabar(@RequestBody Medicamento m){
        return s.grabar(m);
    }
    @DeleteMapping("/eliminar/{idMed}")
    public void eliminar(@PathVariable Long idMed){
        s.eliminar(idMed);
    }
    @GetMapping("/buscar/{idMed}")
    public Medicamento buscar(@PathVariable Long idMed){
        return s.buscar(idMed);
    }
    @GetMapping("/listar")
    public List<Medicamento>listar(){
        return s.listar();
    }
    @PutMapping("/actualizar/{idMed}")
    public Medicamento actualizar(@PathVariable Long idMed,@RequestBody Medicamento m){
        return s.actualizar(idMed, m);
    }
}

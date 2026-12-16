package CentroMedico.MicroAtencion;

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
@RequestMapping("/atencionmedica")
public class Control {
    @Autowired
    private Servicio s;
    
    @PostMapping("/grabar")
    public AtencionMedica grabar(@RequestBody AtencionMedica a){
    return s.grabar(a);
    }
    
    @DeleteMapping("/eliminar/{idAtencion}")
    public void eliminar(@PathVariable Long idAtencion){
        s.eliminar(idAtencion);
    }
    
    @GetMapping("/buscar/{idAtencion}")
    public AtencionMedica buscar(@PathVariable Long idAtencion){
        return s.buscar(idAtencion);
    }
    
    @GetMapping("/listar")
    public List<AtencionMedica>listar(){
        return s.listar();
    }
    
    @PutMapping("/actualizar/{idAtencion}")
    public AtencionMedica actualizar(@PathVariable Long idAtencion,@RequestBody AtencionMedica a){
        return s.actualizar(idAtencion, a);
    }
    
    @GetMapping("/listar/{dni}")
    public List<AtencionMedica> listarPorPaciente(@PathVariable String dni) {
        return s.listarPorPaciente(dni);
    }
}

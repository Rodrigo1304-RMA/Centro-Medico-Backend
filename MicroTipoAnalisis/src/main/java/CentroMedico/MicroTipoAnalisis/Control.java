package CentroMedico.MicroTipoAnalisis;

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
@RequestMapping("/tipoanalisis")
public class Control {
    @Autowired
    private Servicio s;
    @PostMapping("/grabar")
    public TipoAnalisis grabar(@RequestBody TipoAnalisis a){
        return s.grabar(a);
    }
    @DeleteMapping("/eliminar/{idTipo}")
    public void eliminar(@PathVariable Long idTipo){
        s.eliminar(idTipo);
    }
    @GetMapping("/buscar/{idTipo}")
    public TipoAnalisis buscar(@PathVariable Long idTipo){
        return s.buscar(idTipo);
    }
    @GetMapping("/listar")
    public List<TipoAnalisis>listar(){
        return s.listar();
    }
    @PutMapping("/actualizar/{idTipo}")
    public TipoAnalisis actualizar(@PathVariable Long idTipo,@RequestBody TipoAnalisis a){
        return s.actualizar(idTipo, a);
    }
}

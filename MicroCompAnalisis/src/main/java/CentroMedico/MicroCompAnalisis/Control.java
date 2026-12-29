package CentroMedico.MicroCompAnalisis;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/compAnalisis")
public class Control {
    @Autowired
    private Servicio s;

    @PostMapping("/nuevaAnalisis")
    public void nuevaAnalisis(){ 
        s.nuevaAnalisis(); 
    }

    @GetMapping("/listarTipoAnalisis")
    public List<TipoAnalisis> listarTipoAnalisis(){ 
        return s.listarTipoAnalisis(); 
    }

    @PostMapping("/agregarTipoAnalisis")
    public void agregarTipoAnalisis(@RequestBody Entrada e){ 
        s.agregarTipoAnalisis(e); 
    }

    @DeleteMapping("/quitarTipoAnalisis/{idLin}")
    public void quitarTipoAnalisis(@PathVariable Long idLin){ 
        s.quitarTipoAnalisis(idLin); 
    }

    @GetMapping("/verAnalisis")
    public Salida verAnalisis(){ 
        return s.verAnalisis(); 
    }
    
    @GetMapping("/verTotal")
    public double verTotal(){
        return s.verTotal();
    }
}
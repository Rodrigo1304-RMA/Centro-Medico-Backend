package CentroMedico.MicroCompReceta;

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
@RequestMapping("/compReceta")
public class Control {
    @Autowired
    private Servicio s;

    @PostMapping("/nuevaReceta")
    public void nuevaReceta(){ 
        s.nuevaReceta(); 
    }

    @GetMapping("/listarMedicamento")
    public List<Medicamento> listarMedicamento(){ 
        return s.listarMedicamento(); 
    }

    @PostMapping("/agregarMedicamento")
    public void agregarMedicamento(@RequestBody Entrada e){ 
        s.agregarMedicamento(e); 
    }

    @DeleteMapping("/quitarMedicamento/{idLin}")
    public void quitarMedicamento(@PathVariable Long idLin){ 
        s.quitarMedicamento(idLin); 
    }

    @GetMapping("/verReceta")
    public Salida verReceta(){ 
        return s.verReceta(); 
    }
    @GetMapping("/verTotal")
    public double verTotal(){
        return s.verTotal();
    }
}

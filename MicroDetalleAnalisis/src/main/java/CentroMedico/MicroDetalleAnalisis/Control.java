package CentroMedico.MicroDetalleAnalisis;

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
@RequestMapping("/detalleanalisis")
public class Control {
    @Autowired
    private Servicio s;

    @DeleteMapping("/limpiar")
    public void limpiar() {
        s.limpiar();
    }

    @PostMapping("/agregar")
    public void agregar(@RequestBody DetalleAnalisis lin) {
        s.agregar(lin);
    }

    @DeleteMapping("/quitar/{idLin}")
    public void quitar(@PathVariable Long idLin) {
        s.quitar(idLin);
    }

    @GetMapping("/listar")
    public List<DetalleAnalisis> listar() {
        return s.listar();
    }
    @GetMapping("/getTotal")
    public double getTotal(){
        return s.getTotal();
    }
}
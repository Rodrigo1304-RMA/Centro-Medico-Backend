package CentroMedico.MicroDetalleAnalisis;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {
    @Autowired
    private Repositorio r;

    public void limpiar() {
        r.deleteAll();
    }

    public void agregar(DetalleAnalisis lin) {
        r.save(lin);
    }

    public void quitar(Long idLin) {
        r.deleteById(idLin);
    }

    public List<DetalleAnalisis> listar() {
        return r.findAll();
    }
    public double getTotal(){
        return r.findAll().stream().mapToDouble(DetalleAnalisis::getImporte).sum();
    }
}
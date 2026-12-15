package CentroMedico.MicroCompReceta;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class Servicio {
    @Autowired
    private RestTemplate rt;

    public void nuevaReceta(){
        rt.delete("http://MicroDetalleReceta/recetadetalle/limpiar");
    }
    
    public void agregarMedicamento(Entrada e){
        Medicamento med=rt.getForObject("http://MicroMedicamento/medicamento/buscar/"+e.getIdMed(), Medicamento.class);
        DetalleReceta lin=new DetalleReceta(med.getNom(), med.getPre(), e.getCan(), e.getFrec(), e.getDur());
        rt.postForObject("http://MicroDetalleReceta/recetadetalle/agregar", lin, void.class);
    }
    
    public List<Medicamento> listarMedicamento(){
        Medicamento[] arr=rt.getForObject("http://MicroMedicamento/medicamento/listar", Medicamento[].class);
        return Arrays.asList(arr);
    }
 
    public void quitarMedicamento(Long idLin){
        rt.delete("http://MicroDetalleReceta/recetadetalle/quitar/"+idLin);
    }
    public double verTotal(){
        return rt.getForObject("http://MicroDetalleReceta/recetadetalle/getTotal", double.class);
    }
    
    public Salida verReceta(){
    DetalleReceta[] arr=rt.getForObject("http://MicroDetalleReceta/recetadetalle/listar", DetalleReceta[].class);
    Double tot = rt.getForObject("http://MicroDetalleReceta/recetadetalle/getTotal", Double.class);
    List<DetalleReceta> lista = (arr != null) ? Arrays.asList(arr) : Collections.emptyList();
    double montoTot = (tot != null) ? tot : 0.0;
    return new Salida(lista, montoTot);
    }
    
}

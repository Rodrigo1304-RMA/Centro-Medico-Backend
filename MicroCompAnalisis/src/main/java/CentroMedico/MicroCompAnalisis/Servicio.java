package CentroMedico.MicroCompAnalisis;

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

    public void nuevaAnalisis() {
        rt.delete("http://MicroDetalleAnalisis/detalleanalisis/limpiar");
    }
    
    public List<TipoAnalisis> listarTipoAnalisis(){
        TipoAnalisis[] arr=rt.getForObject("http://MicroTipoAnalisis/tipoanalisis/listar", TipoAnalisis[].class);
        return Arrays.asList(arr);
    }
    
    public void agregarTipoAnalisis(Entrada e){
        TipoAnalisis ta=rt.getForObject("http://MicroTipoAnalisis/tipoanalisis/buscar/"+e.getIdTipo(), TipoAnalisis.class);
        DetalleAnalisis lin=new DetalleAnalisis(ta.getNom(), ta.getPre(), e.getInd());
        rt.postForLocation("http://MicroDetalleAnalisis/detalleanalisis/agregar", lin);
    }
    
    public void quitarTipoAnalisis(Long idLin){
        rt.delete("http://MicroDetalleAnalisis/detalleanalisis/quitar/"+idLin);
    }
    
    public Salida verAnalisis() {
    DetalleAnalisis[] arr = rt.getForObject("http://MicroDetalleAnalisis/detalleanalisis/listar", DetalleAnalisis[].class);
    Double tot = rt.getForObject("http://MicroDetalleAnalisis/detalleanalisis/getTotal", Double.class);
    List<DetalleAnalisis> lista = (arr != null) ? Arrays.asList(arr) : Collections.emptyList();
    double montoTot = (tot != null) ? tot : 0.0;
    return new Salida(lista, montoTot);
    }
    
    public double verTotal() {
        Double tot = rt.getForObject("http://MicroDetalleAnalisis/detalleanalisis/getTotal", Double.class);
        return (tot != null) ? tot : 0.0;
    }
}
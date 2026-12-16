package CentroMedico.MicroCompHistoria;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class Servicio {

    @Autowired
    private RestTemplate rt;

    public Enfermera validarEnfermera(Long idEnfermera) {
        String url = "http://MicroEnfermera/enfermera/validar/" + idEnfermera;
        return rt.getForObject(url, Enfermera.class);
    }

    public Paciente buscarPaciente(String dni) {
        String url = "http://MicroPaciente/paciente/buscar/" + dni;
        return rt.getForObject(url, Paciente.class);
    }

    public List<AtencionMedica> listarAtencionesMedicas(String dni) {
        String url = "http://MicroAtencion/atencionmedica/listar/" + dni;
        AtencionMedica[] lista = rt.getForObject(url, AtencionMedica[].class);
        return lista != null ? Arrays.asList(lista) : Collections.emptyList();
    }

    public Salida grabarHistoria(Entrada e) {
        // 1. Validar enfermera
        Enfermera enf = validarEnfermera(e.getIdEnfermera());
        if (enf == null) {
            throw new RuntimeException("Enfermera no encontrada con ID: " + e.getIdEnfermera());
        }

        // 2. Buscar paciente
        Paciente pac = buscarPaciente(e.getDni());
        if (pac == null) {
            throw new RuntimeException("Paciente no encontrado con DNI: " + e.getDni());
        }

        // 3. Buscar si ya tiene historia en MicroHistoria; si no, grabarla
        String urlBuscar = "http://MicroHistoria/historiamedica/buscar/dni/" + e.getDni();
        HistoriaMedica hist = rt.getForObject(urlBuscar, HistoriaMedica.class);

        if (hist == null) {
            String nombreCompleto = pac.getNombres() + " " + pac.getApellidos();
            HistoriaMedica nueva = new HistoriaMedica(
                pac.getDni(),
                nombreCompleto,
                pac.getFechaNacimiento(),
                new Date()
            );
            String urlGrabar = "http://MicroHistoria/historiamedica/grabar";
            hist = rt.postForObject(urlGrabar, nueva, HistoriaMedica.class);
        }

        // 4. Listar atenciones médicas del paciente
        List<AtencionMedica> atenciones = listarAtencionesMedicas(e.getDni());

        // 5. Armar Salida
        Salida sal = new Salida();
        sal.setIdHistoria(hist.getIdHistoria());
        sal.setPaciente(pac);
        sal.setAtencion(atenciones);
        sal.setEnfermera(enf);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sal.setFechaCreacion(hist.getFechaCreacion() != null ? sdf.format(hist.getFechaCreacion()) : sdf.format(new Date()));

        return sal;
    }
}

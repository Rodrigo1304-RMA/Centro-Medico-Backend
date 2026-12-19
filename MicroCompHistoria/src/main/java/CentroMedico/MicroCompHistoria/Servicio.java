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

    public List<CitaMedica> listarCitas(String dni) {
        try {
            // Verifica que el nombre del servicio y la ruta coincidan con tu MicroCita
            String url = "http://MicroCita/citamedica/listar/" + dni;
            CitaMedica[] lista = rt.getForObject(url, CitaMedica[].class);
            return lista != null ? Arrays.asList(lista) : Collections.emptyList();
        } catch (Exception ex) {
            return Collections.emptyList();
        }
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

        // 4. Listar citas y atenciones médicas del paciente
        List<CitaMedica> citas = listarCitas(e.getDni());
        List<AtencionMedica> atenciones = listarAtencionesMedicas(e.getDni());

        // 5. Calcular total (si AtencionMedica tiene getTotal() o getCosto(), súmalo aquí)
        double total = 0.0;
        /*
        for (AtencionMedica a : atenciones) {
            total += a.getTotal();
        }
        */

        // 6. Armar Salida con los 7 campos
        Salida sal = new Salida();
        sal.setIdHistoria(hist.getIdHistoria());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sal.setFechaCreacion(hist.getFechaCreacion() != null ? sdf.format(hist.getFechaCreacion()) : sdf.format(new Date()));
        sal.setPaciente(pac);
        sal.setEnfermera(enf);
        sal.setCitas(citas);
        sal.setAtencion(atenciones);
        sal.setTotal(total);

        return sal;
    }
}

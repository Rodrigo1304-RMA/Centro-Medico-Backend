package CentroMedico.MicroCompAtencion;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@Service
public class Servicio {

    @Autowired
    private RestTemplate rt;

    private record ContextoAtencion(Long idMedico, String dniPaciente, Long idCita) {}

    private final Map<Long, ContextoAtencion> historialContexto = new ConcurrentHashMap<>();
    private volatile Long ultimoIdAtencion = null;

    public Medico validarMedico(Long idMedico, String pass) {
        return rt.postForObject(
            "http://MicroMedico/medico/validar",
            new EntradaMedico(idMedico, pass),
            Medico.class
        );
    }

    public CitaMedica buscarCita(Long idCita) {
        return rt.getForObject(
            "http://MicroCita/cita/buscar/" + idCita,
            CitaMedica.class
        );
    }

    public HistoriaMedica buscarHistoria(String dni) {
        return rt.getForObject(
            "http://MicroHistoria/historiamedica/buscar/dni/" + dni,
            HistoriaMedica.class
        );
    }

    public Salida grabarAtencion(Entrada e) {
        Medico m = validarMedico(e.getIdMedico(), e.getPass());
        if (m == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Médico o contraseña incorrectos");
        }

        CitaMedica cita = buscarCita(e.getIdCita());
        if (cita == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La cita no existe");
        }

        HistoriaMedica h = buscarHistoria(e.getDniPaciente());
        if (h == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe historia médica para ese DNI");
        }

        AtencionMedica a = new AtencionMedica(
            null,
            LocalDate.now().toString(),
            e.getDiagnostico(),
            e.getTratamiento()
        );

        AtencionMedica g = rt.postForObject(
            "http://MicroAtencion/atencionmedica/grabar",
            a,
            AtencionMedica.class
        );
        if (g == null || g.getIdAtencion() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "No se pudo grabar la atención médica");
        }

        AtencionMedica atencionGrabada = rt.getForObject(
            "http://MicroAtencion/atencionmedica/buscar/" + g.getIdAtencion(),
            AtencionMedica.class
        );
        if (atencionGrabada == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontró la atención recién grabada");
        }

        Long idGrabado = atencionGrabada.getIdAtencion();
        historialContexto.put(
            idGrabado,
            new ContextoAtencion(e.getIdMedico(), e.getDniPaciente(), e.getIdCita())
        );
        ultimoIdAtencion = idGrabado;

        return armarSalida(atencionGrabada, m, h, cita, e.isComReceta(), e.isComAnalisis());
    }

    public Salida verAtencion() {
        return verAtencion(null, null, null, null);
    }

    public Salida verAtencion(Long idAtencion, Long idMedico, String dniPaciente, Long idCita) {
        Long idObjetivo = (idAtencion != null) ? idAtencion : ultimoIdAtencion;
        if (idObjetivo == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "No hay atención registrada aún ni se indicó idAtencion"
            );
        }

        AtencionMedica g = rt.getForObject(
            "http://MicroAtencion/atencionmedica/buscar/" + idObjetivo,
            AtencionMedica.class
        );
        if (g == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La atención no existe");
        }

        ContextoAtencion ctx = historialContexto.get(idObjetivo);
        Long medicoIdFinal = (idMedico != null) ? idMedico : (ctx != null ? ctx.idMedico() : null);
        String dniFinal = (dniPaciente != null && !dniPaciente.isBlank()) ? dniPaciente : (ctx != null ? ctx.dniPaciente() : null);
        Long citaIdFinal = (idCita != null) ? idCita : (ctx != null ? ctx.idCita() : null);

        if (idMedico != null || (dniPaciente != null && !dniPaciente.isBlank()) || idCita != null) {
            historialContexto.put(idObjetivo, new ContextoAtencion(medicoIdFinal, dniFinal, citaIdFinal));
            ultimoIdAtencion = idObjetivo;
        }

        Medico m = (medicoIdFinal != null)
            ? rt.getForObject("http://MicroMedico/medico/buscar/" + medicoIdFinal, Medico.class)
            : null;
        HistoriaMedica h = (dniFinal != null && !dniFinal.isBlank())
            ? buscarHistoria(dniFinal)
            : null;
        CitaMedica cita = (citaIdFinal != null)
            ? buscarCita(citaIdFinal)
            : null;

        return armarSalida(g, m, h, cita, true, true);
    }

    private Salida armarSalida(
            AtencionMedica g,
            Medico m,
            HistoriaMedica h,
            CitaMedica cita,
            boolean conReceta,
            boolean conAnalisis) {

        Salida s = new Salida();
        s.setFechaCreacion(LocalDate.now().toString());
        s.setHoraCreacion(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        s.setAtencion(g);
        s.setMedico(m);
        s.setPaciente(h);
        s.setCita(cita);

        if (conReceta) {
            s.setReceta(rt.getForObject("http://MicroCompReceta/compReceta/verReceta", Receta.class));
        }
        if (conAnalisis) {
            s.setAnalisis(rt.getForObject("http://MicroCompAnalisis/compAnalisis/verAnalisis", Analisis.class));
        }
        return s;
    }
}
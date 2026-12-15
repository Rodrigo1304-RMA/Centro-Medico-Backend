package CentroMedico.MicroHistoria;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repositorio extends JpaRepository<HistoriaMedica, Long> {
    Optional<HistoriaMedica> findByDni(String dni);
}

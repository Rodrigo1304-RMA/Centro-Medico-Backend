package CentroMedico.MicroDetalleReceta;

import org.springframework.data.jpa.repository.JpaRepository;

public interface Repositorio extends JpaRepository<DetalleReceta, Long> {
    
}

package co.edu.sena.calificaciones.repository;

import co.edu.sena.calificaciones.domain.Evidencia;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EvidenciaRepository extends JpaRepository<Evidencia, Long> {

	List<Evidencia> findAllByOrderByCodigoAsc();
}

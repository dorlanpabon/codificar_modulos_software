package co.edu.sena.calificaciones.repository;

import co.edu.sena.calificaciones.domain.Calificacion;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalificacionRepository extends JpaRepository<Calificacion, Long> {

	@EntityGraph(attributePaths = {"aprendiz", "aprendiz.ficha", "instructor", "evidencia"})
	List<Calificacion> findAllByOrderByFechaRegistroDesc();
}

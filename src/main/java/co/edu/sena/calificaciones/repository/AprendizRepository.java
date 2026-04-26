package co.edu.sena.calificaciones.repository;

import co.edu.sena.calificaciones.domain.Aprendiz;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AprendizRepository extends JpaRepository<Aprendiz, Long> {

	@EntityGraph(attributePaths = "ficha")
	List<Aprendiz> findAllByOrderByNombreAsc();
}

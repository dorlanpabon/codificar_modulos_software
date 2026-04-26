package co.edu.sena.calificaciones.repository;

import co.edu.sena.calificaciones.domain.Instructor;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {

	List<Instructor> findAllByOrderByNombreAsc();
}

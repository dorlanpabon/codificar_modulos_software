package co.edu.sena.calificaciones.repository;

import co.edu.sena.calificaciones.domain.Ficha;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FichaRepository extends JpaRepository<Ficha, Long> {
}

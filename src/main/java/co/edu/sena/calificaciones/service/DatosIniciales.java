package co.edu.sena.calificaciones.service;

import co.edu.sena.calificaciones.domain.Aprendiz;
import co.edu.sena.calificaciones.domain.Calificacion;
import co.edu.sena.calificaciones.domain.Evidencia;
import co.edu.sena.calificaciones.domain.Ficha;
import co.edu.sena.calificaciones.domain.Instructor;
import co.edu.sena.calificaciones.repository.AprendizRepository;
import co.edu.sena.calificaciones.repository.CalificacionRepository;
import co.edu.sena.calificaciones.repository.EvidenciaRepository;
import co.edu.sena.calificaciones.repository.FichaRepository;
import co.edu.sena.calificaciones.repository.InstructorRepository;
import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DatosIniciales implements CommandLineRunner {

	private final FichaRepository fichaRepository;
	private final AprendizRepository aprendizRepository;
	private final InstructorRepository instructorRepository;
	private final EvidenciaRepository evidenciaRepository;
	private final CalificacionRepository calificacionRepository;

	public DatosIniciales(FichaRepository fichaRepository,
			AprendizRepository aprendizRepository,
			InstructorRepository instructorRepository,
			EvidenciaRepository evidenciaRepository,
			CalificacionRepository calificacionRepository) {
		this.fichaRepository = fichaRepository;
		this.aprendizRepository = aprendizRepository;
		this.instructorRepository = instructorRepository;
		this.evidenciaRepository = evidenciaRepository;
		this.calificacionRepository = calificacionRepository;
	}

	@Override
	@Transactional
	public void run(String... args) {
		if (calificacionRepository.count() > 0) {
			return;
		}

		Ficha ficha = fichaRepository.save(new Ficha("2879634", "Analisis y desarrollo de software"));
		Aprendiz aprendizUno = aprendizRepository.save(new Aprendiz(
				"Laura Perez", "1002456789", "laura.perez@misena.edu.co", ficha));
		Aprendiz aprendizDos = aprendizRepository.save(new Aprendiz(
				"Andres Rojas", "1002456790", "andres.rojas@misena.edu.co", ficha));

		Instructor instructor = instructorRepository.save(new Instructor(
				"Camila Torres", "camila.torres@sena.edu.co", "Java y Spring Boot"));

		Evidencia evidenciaUno = evidenciaRepository.save(new Evidencia(
				"GA7-220501096-AA3-EV01",
				"Codificacion de modulos del software",
				"Modulo web con Spring Boot, Hibernate y Thymeleaf.",
				"Construir modulos de software usando frameworks Java."));
		Evidencia evidenciaDos = evidenciaRepository.save(new Evidencia(
				"GA7-220501096-AA2-EV02",
				"Diseno de prototipo funcional",
				"Prototipo base para el modulo de calificaciones.",
				"Aplicar artefactos del ciclo de vida del software."));

		calificacionRepository.save(new Calificacion(aprendizUno, instructor, evidenciaUno,
				BigDecimal.valueOf(92), "Cumple criterios tecnicos y documentacion."));
		calificacionRepository.save(new Calificacion(aprendizDos, instructor, evidenciaDos,
				BigDecimal.valueOf(64), "Debe fortalecer validaciones y presentacion."));
	}
}

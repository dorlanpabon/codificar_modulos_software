package co.edu.sena.calificaciones;

import co.edu.sena.calificaciones.dto.CalificacionForm;
import co.edu.sena.calificaciones.repository.AprendizRepository;
import co.edu.sena.calificaciones.repository.CalificacionRepository;
import co.edu.sena.calificaciones.repository.EvidenciaRepository;
import co.edu.sena.calificaciones.repository.InstructorRepository;
import co.edu.sena.calificaciones.service.CalificacionService;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class CalificacionesEvidenciasApplicationTests {

	@Autowired
	private CalificacionService calificacionService;

	@Autowired
	private CalificacionRepository calificacionRepository;

	@Autowired
	private AprendizRepository aprendizRepository;

	@Autowired
	private InstructorRepository instructorRepository;

	@Autowired
	private EvidenciaRepository evidenciaRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void registraCalificacionConHibernate() {
		long totalAntes = calificacionRepository.count();
		CalificacionForm form = new CalificacionForm();
		form.setAprendizId(aprendizRepository.findAll().getFirst().getId());
		form.setInstructorId(instructorRepository.findAll().getFirst().getId());
		form.setEvidenciaId(evidenciaRepository.findAll().getFirst().getId());
		form.setNota(BigDecimal.valueOf(88.5));
		form.setObservaciones("Registro creado desde prueba de integracion.");

		calificacionService.registrarCalificacion(form);

		assertThat(calificacionRepository.count()).isEqualTo(totalAntes + 1);
	}
}

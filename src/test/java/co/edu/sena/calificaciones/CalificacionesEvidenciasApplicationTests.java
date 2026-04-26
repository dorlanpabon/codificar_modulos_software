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
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
		"app.security.demo-user=instructor",
		"app.security.demo-password=Sena2026*"
})
@AutoConfigureMockMvc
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

	@Autowired
	private MockMvc mockMvc;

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

	@Test
	@WithMockUser(username = "instructor", roles = "INSTRUCTOR")
	void renderizaFrontendDeCalificaciones() throws Exception {
		mockMvc.perform(get("/calificaciones"))
				.andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Promedio general")));

		mockMvc.perform(get("/calificaciones/nueva"))
				.andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Datos de evaluacion")));
	}

	@Test
	void protegeModuloConLogin() throws Exception {
		mockMvc.perform(get("/calificaciones"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/login"));

		mockMvc.perform(get("/login"))
				.andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Inicio de sesion")));
	}
}

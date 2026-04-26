package co.edu.sena.calificaciones.service;

import co.edu.sena.calificaciones.domain.Aprendiz;
import co.edu.sena.calificaciones.domain.Calificacion;
import co.edu.sena.calificaciones.domain.Evidencia;
import co.edu.sena.calificaciones.domain.Instructor;
import co.edu.sena.calificaciones.dto.CalificacionForm;
import co.edu.sena.calificaciones.repository.AprendizRepository;
import co.edu.sena.calificaciones.repository.CalificacionRepository;
import co.edu.sena.calificaciones.repository.EvidenciaRepository;
import co.edu.sena.calificaciones.repository.InstructorRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CalificacionService {

	private final AprendizRepository aprendizRepository;
	private final InstructorRepository instructorRepository;
	private final EvidenciaRepository evidenciaRepository;
	private final CalificacionRepository calificacionRepository;

	public CalificacionService(AprendizRepository aprendizRepository,
			InstructorRepository instructorRepository,
			EvidenciaRepository evidenciaRepository,
			CalificacionRepository calificacionRepository) {
		this.aprendizRepository = aprendizRepository;
		this.instructorRepository = instructorRepository;
		this.evidenciaRepository = evidenciaRepository;
		this.calificacionRepository = calificacionRepository;
	}

	@Transactional(readOnly = true)
	public List<Calificacion> listarCalificaciones() {
		return calificacionRepository.findAllByOrderByFechaRegistroDesc();
	}

	@Transactional(readOnly = true)
	public List<Aprendiz> listarAprendices() {
		return aprendizRepository.findAllByOrderByNombreAsc();
	}

	@Transactional(readOnly = true)
	public List<Instructor> listarInstructores() {
		return instructorRepository.findAllByOrderByNombreAsc();
	}

	@Transactional(readOnly = true)
	public List<Evidencia> listarEvidencias() {
		return evidenciaRepository.findAllByOrderByCodigoAsc();
	}

	@Transactional
	public Calificacion registrarCalificacion(CalificacionForm form) {
		Aprendiz aprendiz = aprendizRepository.findById(form.getAprendizId())
				.orElseThrow(() -> new IllegalArgumentException("Aprendiz no existe"));
		Instructor instructor = instructorRepository.findById(form.getInstructorId())
				.orElseThrow(() -> new IllegalArgumentException("Instructor no existe"));
		Evidencia evidencia = evidenciaRepository.findById(form.getEvidenciaId())
				.orElseThrow(() -> new IllegalArgumentException("Evidencia no existe"));

		Calificacion calificacion = new Calificacion(aprendiz, instructor, evidencia,
				form.getNota(), form.getObservaciones());
		return calificacionRepository.save(calificacion);
	}
}

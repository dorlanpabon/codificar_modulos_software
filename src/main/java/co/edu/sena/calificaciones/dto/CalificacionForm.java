package co.edu.sena.calificaciones.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class CalificacionForm {

	@NotNull(message = "Seleccione un aprendiz")
	private Long aprendizId;

	@NotNull(message = "Seleccione un instructor")
	private Long instructorId;

	@NotNull(message = "Seleccione una evidencia")
	private Long evidenciaId;

	@NotNull(message = "Digite la nota")
	@DecimalMin(value = "0.0", message = "La nota minima es 0")
	@DecimalMax(value = "100.0", message = "La nota maxima es 100")
	private BigDecimal nota;

	@Size(max = 500, message = "Maximo 500 caracteres")
	private String observaciones;

	public Long getAprendizId() {
		return aprendizId;
	}

	public void setAprendizId(Long aprendizId) {
		this.aprendizId = aprendizId;
	}

	public Long getInstructorId() {
		return instructorId;
	}

	public void setInstructorId(Long instructorId) {
		this.instructorId = instructorId;
	}

	public Long getEvidenciaId() {
		return evidenciaId;
	}

	public void setEvidenciaId(Long evidenciaId) {
		this.evidenciaId = evidenciaId;
	}

	public BigDecimal getNota() {
		return nota;
	}

	public void setNota(BigDecimal nota) {
		this.nota = nota;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
}

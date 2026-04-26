package co.edu.sena.calificaciones.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "calificaciones")
public class Calificacion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	private Aprendiz aprendiz;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	private Instructor instructor;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	private Evidencia evidencia;

	@NotNull
	@DecimalMin("0.0")
	@DecimalMax("100.0")
	@Column(nullable = false, precision = 5, scale = 2)
	private BigDecimal nota;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private EstadoCalificacion estado;

	@Size(max = 500)
	@Column(length = 500)
	private String observaciones;

	@Column(nullable = false)
	private LocalDateTime fechaRegistro;

	protected Calificacion() {
	}

	public Calificacion(Aprendiz aprendiz, Instructor instructor, Evidencia evidencia,
			BigDecimal nota, String observaciones) {
		this.aprendiz = aprendiz;
		this.instructor = instructor;
		this.evidencia = evidencia;
		this.nota = nota;
		this.observaciones = observaciones;
		this.estado = EstadoCalificacion.desdeNota(nota);
	}

	// Auditoria simple antes de insertar el registro en la base H2.
	@PrePersist
	void prePersist() {
		if (fechaRegistro == null) {
			fechaRegistro = LocalDateTime.now();
		}
	}

	public Long getId() {
		return id;
	}

	public Aprendiz getAprendiz() {
		return aprendiz;
	}

	public Instructor getInstructor() {
		return instructor;
	}

	public Evidencia getEvidencia() {
		return evidencia;
	}

	public BigDecimal getNota() {
		return nota;
	}

	public EstadoCalificacion getEstado() {
		return estado;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}
}

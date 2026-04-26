package co.edu.sena.calificaciones.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "evidencias")
public class Evidencia {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Column(nullable = false, unique = true, length = 40)
	private String codigo;

	@NotBlank
	@Column(nullable = false, length = 160)
	private String nombre;

	@Size(max = 500)
	@Column(length = 500)
	private String descripcion;

	@NotBlank
	@Column(nullable = false, length = 180)
	private String resultadoAprendizaje;

	protected Evidencia() {
	}

	public Evidencia(String codigo, String nombre, String descripcion, String resultadoAprendizaje) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.resultadoAprendizaje = resultadoAprendizaje;
	}

	public Long getId() {
		return id;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public String getResultadoAprendizaje() {
		return resultadoAprendizaje;
	}
}

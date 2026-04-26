package co.edu.sena.calificaciones.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "aprendices")
public class Aprendiz {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Column(nullable = false, length = 120)
	private String nombre;

	@NotBlank
	@Column(nullable = false, unique = true, length = 30)
	private String documento;

	@Email
	@NotBlank
	@Column(nullable = false, unique = true, length = 120)
	private String correo;

	// Hibernate resuelve la relacion con la ficha solo cuando la vista la necesita.
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	private Ficha ficha;

	protected Aprendiz() {
	}

	public Aprendiz(String nombre, String documento, String correo, Ficha ficha) {
		this.nombre = nombre;
		this.documento = documento;
		this.correo = correo;
		this.ficha = ficha;
	}

	public Long getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDocumento() {
		return documento;
	}

	public String getCorreo() {
		return correo;
	}

	public Ficha getFicha() {
		return ficha;
	}
}

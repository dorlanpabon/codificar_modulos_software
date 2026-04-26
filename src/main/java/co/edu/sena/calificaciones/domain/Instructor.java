package co.edu.sena.calificaciones.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "instructores")
public class Instructor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Column(nullable = false, length = 120)
	private String nombre;

	@Email
	@NotBlank
	@Column(nullable = false, unique = true, length = 120)
	private String correo;

	@NotBlank
	@Column(nullable = false, length = 80)
	private String especialidad;

	protected Instructor() {
	}

	public Instructor(String nombre, String correo, String especialidad) {
		this.nombre = nombre;
		this.correo = correo;
		this.especialidad = especialidad;
	}

	public Long getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getCorreo() {
		return correo;
	}

	public String getEspecialidad() {
		return especialidad;
	}
}

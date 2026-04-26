package co.edu.sena.calificaciones.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "fichas")
public class Ficha {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Column(nullable = false, unique = true, length = 20)
	private String numero;

	@NotBlank
	@Column(nullable = false, length = 160)
	private String programa;

	protected Ficha() {
	}

	public Ficha(String numero, String programa) {
		this.numero = numero;
		this.programa = programa;
	}

	public Long getId() {
		return id;
	}

	public String getNumero() {
		return numero;
	}

	public String getPrograma() {
		return programa;
	}
}

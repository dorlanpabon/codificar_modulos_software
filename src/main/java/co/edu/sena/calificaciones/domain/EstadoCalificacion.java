package co.edu.sena.calificaciones.domain;

import java.math.BigDecimal;

public enum EstadoCalificacion {
	APROBADA,
	NO_APROBADA;

	public static EstadoCalificacion desdeNota(BigDecimal nota) {
		return nota.compareTo(BigDecimal.valueOf(70)) >= 0 ? APROBADA : NO_APROBADA;
	}
}

package co.edu.sena.calificaciones.dto;

import java.math.BigDecimal;

public record ResumenCalificaciones(
		long totalAprendices,
		long totalInstructores,
		long totalEvidencias,
		int totalCalificaciones,
		long aprobadas,
		long noAprobadas,
		BigDecimal promedio) {
}

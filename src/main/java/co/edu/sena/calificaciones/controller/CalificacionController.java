package co.edu.sena.calificaciones.controller;

import co.edu.sena.calificaciones.domain.Calificacion;
import co.edu.sena.calificaciones.dto.CalificacionForm;
import co.edu.sena.calificaciones.service.CalificacionService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/calificaciones")
public class CalificacionController {

	private final CalificacionService calificacionService;

	public CalificacionController(CalificacionService calificacionService) {
		this.calificacionService = calificacionService;
	}

	@GetMapping
	public String listar(Model model) {
		List<Calificacion> calificaciones = calificacionService.listarCalificaciones();
		model.addAttribute("calificaciones", calificaciones);
		model.addAttribute("resumen", calificacionService.obtenerResumen(calificaciones));
		return "calificaciones/lista";
	}

	@GetMapping("/nueva")
	public String nueva(Model model) {
		model.addAttribute("calificacionForm", new CalificacionForm());
		cargarCatalogos(model);
		return "calificaciones/formulario";
	}

	@PostMapping
	public String guardar(@Valid @ModelAttribute CalificacionForm calificacionForm,
			BindingResult bindingResult, Model model) {
		if (bindingResult.hasErrors()) {
			cargarCatalogos(model);
			return "calificaciones/formulario";
		}

		calificacionService.registrarCalificacion(calificacionForm);
		return "redirect:/calificaciones";
	}

	private void cargarCatalogos(Model model) {
		model.addAttribute("aprendices", calificacionService.listarAprendices());
		model.addAttribute("instructores", calificacionService.listarInstructores());
		model.addAttribute("evidencias", calificacionService.listarEvidencias());
	}
}

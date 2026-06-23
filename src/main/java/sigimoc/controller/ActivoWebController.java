package sigimoc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import sigimoc.entity.Activo;
import sigimoc.service.ActivoService;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ActivoWebController {

    private final ActivoService activoService;

    public ActivoWebController(ActivoService activoService) {
        this.activoService = activoService;
    }

    @GetMapping("/activos-web")
    public String listarActivos(Model model) {

        List<Activo> activos = activoService.listar();

        model.addAttribute("activos", activos);

        // KPI: total activos
        model.addAttribute("totalActivos", activos.size());

        // Datos por categoría para gráfico
        List<Object[]> raw = activoService.contarPorCategoria();
        List<String> categorias = new ArrayList<>();
        List<Long> cantidades = new ArrayList<>();
        for (Object[] r : raw) {
            categorias.add((String) r[0]);
            cantidades.add(((Number) r[1]).longValue());
        }

        model.addAttribute("categorias", categorias);
        model.addAttribute("cantidades", cantidades);

        return "activos";
    }

    @GetMapping("/nuevo-activo")
    public String nuevoActivo() {
        return "nuevo-activo";
    }

    @PostMapping("/guardar-activo")
    public String guardarActivo(Activo activo) {

        activoService.guardar(activo);

        return "redirect:/activos-web";
    }
    @GetMapping("/editar/{id}")
public String editar(@PathVariable Long id, Model model){

    model.addAttribute("activo",
            activoService.buscarPorId(id));

    return "editar-activo";
}
@PostMapping("/actualizar")
public String actualizar(Activo activo){

    activoService.guardar(activo);

    return "redirect:/activos-web";
}
@GetMapping("/eliminar/{id}")
public String eliminar(@PathVariable Long id){

    activoService.eliminar(id);

    return "redirect:/activos-web";
}
}
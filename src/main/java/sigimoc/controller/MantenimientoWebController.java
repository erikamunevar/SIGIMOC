package sigimoc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import sigimoc.service.MantenimientoService;
import sigimoc.service.ActivoService;
import sigimoc.entity.Mantenimiento;
import java.util.List;

@Controller
public class MantenimientoWebController {

    private final MantenimientoService mantenimientoService;
    private final ActivoService activoService;

    public MantenimientoWebController(
            MantenimientoService mantenimientoService,
            ActivoService activoService) {

        this.mantenimientoService = mantenimientoService;
        this.activoService = activoService;
    }

    @GetMapping("/mantenimientos")
    public String listar(Model model){

        List<Mantenimiento> list = mantenimientoService.listar();

        model.addAttribute("mantenimientos", list);
        model.addAttribute("totalMantenimientos", list.size());

        long pendientes = list.stream().filter(m -> "Pendiente".equals(m.getEstado())).count();
        long enProceso = list.stream().filter(m -> "Proceso".equals(m.getEstado())).count();
        long finalizados = list.stream().filter(m -> "Finalizado".equals(m.getEstado())).count();

        model.addAttribute("mantenimientoPendientes", pendientes);
        model.addAttribute("mantenimientoProceso", enProceso);
        model.addAttribute("mantenimientoFinalizados", finalizados);

        return "mantenimientos";
    }

    @GetMapping("/nuevo-mantenimiento")
    public String nuevo(Model model){

        model.addAttribute(
                "activos",
                activoService.listar());

        return "nuevo-mantenimiento";
    }

    @PostMapping("/guardar-mantenimiento")
    public String guardar(Mantenimiento mantenimiento){

        mantenimientoService.guardar(mantenimiento);

        return "redirect:/mantenimientos";
    }

    @GetMapping("/notificar/{id}")
    public String notificar(@PathVariable Long id) {
        Mantenimiento m = mantenimientoService.buscarPorId(id);
        if (m == null) {
            return "redirect:/mantenimientos";
        }

        String phone = m.getContactoTelefono() != null && !m.getContactoTelefono().isBlank()
                ? m.getContactoTelefono().replaceAll("[^0-9]", "")
                : "3144884996";

        String msg = "Hola, tiene un mantenimiento programado el " + m.getFechaProgramada()
                + " para el activo " + (m.getActivo() != null ? m.getActivo().getNombre() : "") ;

        try {
            String encoded = java.net.URLEncoder.encode(msg, java.nio.charset.StandardCharsets.UTF_8);
            String url = "https://wa.me/" + phone + "?text=" + encoded;
            return "redirect:" + url;
        } catch (Exception e) {
            return "redirect:/mantenimientos";
        }
    }
}
package sigimoc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import sigimoc.service.ActivoService;
import sigimoc.service.CostoService;
import sigimoc.service.MantenimientoService;

@Controller
public class DashboardController {

    private final ActivoService activoService;
    private final MantenimientoService mantenimientoService;
    private final CostoService costoService;

    public DashboardController(
            ActivoService activoService,
            MantenimientoService mantenimientoService,
            CostoService costoService) {

        this.activoService = activoService;
        this.mantenimientoService = mantenimientoService;
        this.costoService = costoService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute(
                "totalActivos",
                activoService.listar().size());

        model.addAttribute(
                "totalMantenimientos",
                mantenimientoService.listar().size());

        // Temporal mientras no tengas consultas reales
        model.addAttribute(
                "activosOperativos",
                activoService.listar().size());

        model.addAttribute(
                "activosMantenimiento",
                mantenimientoService.listar().size());

long alertas = mantenimientoService.listar()
        .stream()
        .filter(m -> "Pendiente".equals(m.getEstado()))
        .count();

model.addAttribute(
        "alertasPendientes",
        alertas);


        // Total costos y lista
        Double totalCostos =
                costoService.listar()
                        .stream()
                        .mapToDouble(c -> c.getCostoMensual())
                        .sum();

        model.addAttribute("totalCostos", totalCostos);
        model.addAttribute("costos", costoService.listar());

        // Datos de activos por categoría para gráfico
        java.util.List<Object[]> raw = activoService.contarPorCategoria();
        java.util.List<String> categorias = new java.util.ArrayList<>();
        java.util.List<Long> cantidades = new java.util.ArrayList<>();
        for (Object[] r : raw) {
            categorias.add((String) r[0]);
            cantidades.add(((Number) r[1]).longValue());
        }
        model.addAttribute("categorias", categorias);
        model.addAttribute("cantidades", cantidades);

        // Mantenimientos por estado
        java.util.List<sigimoc.entity.Mantenimiento> manten = mantenimientoService.listar();
        long pendientes = manten.stream().filter(m -> "Pendiente".equals(m.getEstado())).count();
        long enProceso = manten.stream().filter(m -> "Proceso".equals(m.getEstado())).count();
        long finalizados = manten.stream().filter(m -> "Finalizado".equals(m.getEstado())).count();

        model.addAttribute("mantenimientoPendientes", pendientes);
        model.addAttribute("mantenimientoProceso", enProceso);
        model.addAttribute("mantenimientoFinalizados", finalizados);

        return "dashboard";
    }
}
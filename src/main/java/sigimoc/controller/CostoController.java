package sigimoc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import sigimoc.service.CostoService;
import sigimoc.entity.Costo;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.stream.Collectors;

@Controller
public class CostoController {

    private final CostoService costoService;

    public CostoController(CostoService costoService) {
        this.costoService = costoService;
    }

    @GetMapping("/costos")
    public String listar(Model model) {

        List<Costo> costos = costoService.listar();
        model.addAttribute("costos", costos);

        double total = costos.stream().mapToDouble(Costo::getCostoMensual).sum();
        model.addAttribute("totalCostos", total);

        Map<String, Double> gastosPorCategoria =
            costos.stream().collect(Collectors.groupingBy(Costo::getCategoria,
                Collectors.summingDouble(Costo::getCostoMensual)));

        model.addAttribute("gastosPorCategoria", gastosPorCategoria);

        // Pasar listas ordenadas para uso en JS
        List<String> categoriasCostos = new ArrayList<>(gastosPorCategoria.keySet());
        List<Double> valoresCostos = categoriasCostos.stream()
            .map(gastosPorCategoria::get)
            .collect(Collectors.toList());

        model.addAttribute("categoriasCostos", categoriasCostos);
        model.addAttribute("valoresCostos", valoresCostos);

        return "costos";
    }
}
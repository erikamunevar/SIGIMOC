package sigimoc.controller;

import org.springframework.web.bind.annotation.*;
import sigimoc.entity.Activo;
import sigimoc.service.ActivoService;

import java.util.List;

@RestController
@RequestMapping("/activos")
public class ActivoController {

    private final ActivoService service;

    public ActivoController(ActivoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Activo> listar() {
        return service.listar();
    }

    @PostMapping
    public Activo guardar(@RequestBody Activo activo) {
        return service.guardar(activo);
    }
}
package sigimoc.service;

import org.springframework.stereotype.Service;
import sigimoc.entity.Mantenimiento;
import sigimoc.repository.MantenimientoRepository;

import java.util.List;

@Service
public class MantenimientoService {

    private final MantenimientoRepository repository;

    public MantenimientoService(MantenimientoRepository repository) {
        this.repository = repository;
    }

    public List<Mantenimiento> listar() {
        return repository.findAll();
    }

    public Mantenimiento guardar(Mantenimiento mantenimiento) {
        return repository.save(mantenimiento);
    }

    public Mantenimiento buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
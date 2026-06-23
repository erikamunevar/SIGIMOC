package sigimoc.service;

import org.springframework.stereotype.Service;
import sigimoc.entity.Activo;
import sigimoc.repository.ActivoRepository;

import java.util.List;

@Service
public class ActivoService {

    private final ActivoRepository repository;

    public ActivoService(ActivoRepository repository) {
        this.repository = repository;
    }

    public List<Activo> listar() {
        return repository.findAll();
    }

    public List<Object[]> contarPorCategoria() {
    return repository.contarPorCategoria();
}

    public Activo guardar(Activo activo) {
        return repository.save(activo);
    }
public Activo buscarPorId(Long id) {
    return repository.findById(id).orElse(null);
}

public void eliminar(Long id) {
    repository.deleteById(id);
}
}
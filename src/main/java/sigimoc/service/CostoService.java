package sigimoc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import sigimoc.entity.Costo;
import sigimoc.repository.CostoRepository;

@Service
public class CostoService {

    private final CostoRepository repository;

    public CostoService(CostoRepository repository) {
        this.repository = repository;
    }

    public List<Costo> listar() {
        return repository.findAll();
    }

    public Costo guardar(Costo costo) {
        return repository.save(costo);
    }
}
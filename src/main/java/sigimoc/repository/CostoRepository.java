package sigimoc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sigimoc.entity.Costo;

public interface CostoRepository
        extends JpaRepository<Costo, Long> {

}
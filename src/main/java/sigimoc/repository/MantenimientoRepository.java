package sigimoc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sigimoc.entity.Mantenimiento;

public interface MantenimientoRepository
        extends JpaRepository<Mantenimiento, Long> {
}
package sigimoc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import sigimoc.entity.Activo;

public interface ActivoRepository
        extends JpaRepository<Activo, Long> {

    @Query("""
    SELECT a.categoria, COUNT(a)
    FROM Activo a
    GROUP BY a.categoria
    """)
    List<Object[]> contarPorCategoria();
}
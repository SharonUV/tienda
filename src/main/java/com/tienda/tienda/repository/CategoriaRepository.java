package com.tienda.tienda.repository;

import com.tienda.tienda.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    // Derivado (limitado): filtra por activos y descripción
    List<Categoria> findByActivoTrueAndDescripcionContaining(String texto);

    // JPQL: JOIN + GROUP BY + HAVING
    @Query("""
        SELECT c FROM Categoria c
        JOIN c.productos p
        WHERE c.activo = true
          AND p.activo = true
          AND c.descripcion LIKE %:texto%
        GROUP BY c
        HAVING COUNT(p) >= :cantidadMin
        ORDER BY COUNT(p) DESC
    """)
    List<Categoria> buscarCategoriasJPQL(@Param("cantidadMin") int cantidadMin,
                                         @Param("texto") String texto);

    // SQL nativa
    @Query(value = """
        SELECT c.* FROM categoria c
        JOIN producto p ON p.categoria_id = c.id
        WHERE c.activo = 1
          AND p.activo = 1
          AND c.descripcion LIKE %:texto%
        GROUP BY c.id
        HAVING COUNT(p.id) >= :cantidadMin
        ORDER BY COUNT(p.id) DESC
    """, nativeQuery = true)
    List<Categoria> buscarCategoriasSQL(@Param("cantidadMin") int cantidadMin,
                                        @Param("texto") String texto);
}
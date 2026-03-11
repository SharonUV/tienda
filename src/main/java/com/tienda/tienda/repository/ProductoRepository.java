package com.tienda.tienda.repository;

import com.tienda.tienda.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Método DERIVADO
    List<Producto> findByActivoTrueAndPrecioBetweenAndExistenciasGreaterThanEqualAndCategoria_ActivoTrueAndCategoria_DescripcionContainingOrderByPrecio(
            double precioMin,
            double precioMax,
            int existenciasMin,
            String descripcionCategoria
    );

    // JPQL con JOIN
    @Query("""
        SELECT p FROM Producto p
        JOIN p.categoria c
        WHERE p.activo = true
          AND c.activo = true
          AND p.precio BETWEEN :min AND :max
          AND p.existencias >= :existencias
          AND c.descripcion LIKE %:texto%
        ORDER BY p.precio ASC
    """)
    List<Producto> buscarAvanzadoJPQL(@Param("min") double min,
                                      @Param("max") double max,
                                      @Param("existencias") int existencias,
                                      @Param("texto") String texto);

    // SQL nativa con JOIN
    @Query(value = """
        SELECT p.* FROM producto p
        JOIN categoria c ON p.categoria_id = c.id
        WHERE p.activo = 1
          AND c.activo = 1
          AND p.precio BETWEEN :min AND :max
          AND p.existencias >= :existencias
          AND c.descripcion LIKE %:texto%
        ORDER BY p.precio ASC
    """, nativeQuery = true)
    List<Producto> buscarAvanzadoSQL(@Param("min") double min,
                                     @Param("max") double max,
                                     @Param("existencias") int existencias,
                                     @Param("texto") String texto);
}
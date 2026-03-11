package com.tienda.tienda.service;

import com.tienda.tienda.model.Producto;
import com.tienda.tienda.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {
    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }

    public List<Producto> buscarDerivado(double min, double max, int existencias, String texto) {
        return repo.findByActivoTrueAndPrecioBetweenAndExistenciasGreaterThanEqualAndCategoria_ActivoTrueAndCategoria_DescripcionContainingOrderByPrecio(
                min, max, existencias, texto
        );
    }

    public List<Producto> buscarJPQL(double min, double max, int existencias, String texto) {
        return repo.buscarAvanzadoJPQL(min, max, existencias, texto);
    }

    public List<Producto> buscarSQL(double min, double max, int existencias, String texto) {
        return repo.buscarAvanzadoSQL(min, max, existencias, texto);
    }
}
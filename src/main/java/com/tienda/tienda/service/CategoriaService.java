package com.tienda.tienda.service;

import com.tienda.tienda.model.Categoria;
import com.tienda.tienda.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaService {
    private final CategoriaRepository repo;

    public CategoriaService(CategoriaRepository repo) {
        this.repo = repo;
    }

    // Derivado con limitación: filtramos la cantidad mínima en memoria
    public List<Categoria> buscarDerivado(int cantidadMin, String texto) {
        return repo.findByActivoTrueAndDescripcionContaining(texto)
                .stream()
                .filter(c -> c.getProductos() != null &&
                             c.getProductos().stream().filter(p -> p.isActivo()).count() >= cantidadMin)
                .collect(Collectors.toList());
    }

    public List<Categoria> buscarJPQL(int cantidadMin, String texto) {
        return repo.buscarCategoriasJPQL(cantidadMin, texto);
    }

    public List<Categoria> buscarSQL(int cantidadMin, String texto) {
        return repo.buscarCategoriasSQL(cantidadMin, texto);
    }
}
package com.tienda.tienda.controller;

import com.tienda.tienda.model.Categoria;
import com.tienda.tienda.model.Producto;
import com.tienda.tienda.service.CategoriaService;
import com.tienda.tienda.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ConsultaController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    public ConsultaController(ProductoService productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    // ---------- HOME ----------
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // ---------- PRODUCTO ----------
    @GetMapping("/producto")
    public String formProducto() {
        return "producto/form";
    }

    // **IMPORTANTE**: todos los @RequestParam llevan NOMBRE explícito
    @GetMapping("/producto/buscar")
    public String buscarProducto(@RequestParam("precioMin") double precioMin,
                                 @RequestParam("precioMax") double precioMax,
                                 @RequestParam("existenciasMin") int existenciasMin,
                                 @RequestParam("descripcionCategoria") String descripcionCategoria,
                                 @RequestParam("modo") String modo,
                                 Model model) {

        List<Producto> resultados;
        if ("jpql".equalsIgnoreCase(modo)) {
            resultados = productoService.buscarJPQL(precioMin, precioMax, existenciasMin, descripcionCategoria);
        } else if ("sql".equalsIgnoreCase(modo)) {
            resultados = productoService.buscarSQL(precioMin, precioMax, existenciasMin, descripcionCategoria);
        } else {
            resultados = productoService.buscarDerivado(precioMin, precioMax, existenciasMin, descripcionCategoria);
        }

        model.addAttribute("resultados", resultados);
        model.addAttribute("modo", modo);
        return "producto/resultados";
    }

    // Endpoint de prueba (JSON) para aislar errores de vista.
    @GetMapping("/producto/probar-json")
    public ResponseEntity<?> probarJson(@RequestParam("precioMin") double precioMin,
                                        @RequestParam("precioMax") double precioMax,
                                        @RequestParam("existenciasMin") int existenciasMin,
                                        @RequestParam("descripcionCategoria") String descripcionCategoria,
                                        @RequestParam("modo") String modo) {

        List<Producto> resultados;
        if ("jpql".equalsIgnoreCase(modo)) {
            resultados = productoService.buscarJPQL(precioMin, precioMax, existenciasMin, descripcionCategoria);
        } else if ("sql".equalsIgnoreCase(modo)) {
            resultados = productoService.buscarSQL(precioMin, precioMax, existenciasMin, descripcionCategoria);
        } else {
            resultados = productoService.buscarDerivado(precioMin, precioMax, existenciasMin, descripcionCategoria);
        }
        return ResponseEntity.ok(resultados);
    }

    // ---------- CATEGORÍA ----------
    @GetMapping("/categoria")
    public String formCategoria() {
        return "categoria/form";
    }

    @GetMapping("/categoria/buscar")
    public String buscarCategoria(@RequestParam("cantidadMinProductos") int cantidadMinProductos,
                                  @RequestParam("textoDescripcion") String textoDescripcion,
                                  @RequestParam("modo") String modo,
                                  Model model) {

        List<Categoria> resultados;
        if ("jpql".equalsIgnoreCase(modo)) {
            resultados = categoriaService.buscarJPQL(cantidadMinProductos, textoDescripcion);
        } else if ("sql".equalsIgnoreCase(modo)) {
            resultados = categoriaService.buscarSQL(cantidadMinProductos, textoDescripcion);
        } else {
            resultados = categoriaService.buscarDerivado(cantidadMinProductos, textoDescripcion);
        }

        model.addAttribute("resultados", resultados);
        model.addAttribute("modo", modo);
        return "categoria/resultados";
    }
}
package com.utp.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.utp.demo.model.Producto;
import com.utp.demo.service.ProductoService;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService servicio;

    public ProductoController(ProductoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Producto> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Producto obtener(@PathVariable int id) {
        return servicio.obtenerPorId(id);
    }
}
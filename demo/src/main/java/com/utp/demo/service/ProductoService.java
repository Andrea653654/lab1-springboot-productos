package com.utp.demo.service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.utp.demo.model.Producto;

@Service
public class ProductoService {

    private List<Producto> lista = new ArrayList<>();

    public ProductoService() {
        lista.add(new Producto(1, "Laptop", 2500));
        lista.add(new Producto(2, "Mouse", 50));
    }

    public List<Producto> listar() {
        return lista;
    }

    public Producto obtenerPorId(int id) {
        return lista.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
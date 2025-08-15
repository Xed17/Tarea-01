package com.example.tarea1.service.service;


import com.example.tarea1.entity.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    Producto create(Producto producto);
    Producto update(Long id, Producto producto);
    void delete(Long id);
    Optional<Producto> getProducto(Long id);
    List<Producto> getProductos();
}

package com.example.tarea1.service.impl;

import com.example.tarea1.entity.Producto;
import com.example.tarea1.repository.ProductoRepository;
import com.example.tarea1.service.service.ProductoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository repository;

    public ProductoServiceImpl(ProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Producto create(Producto producto) {
        return repository.save(producto);
    }

    @Override
    public Producto update(Long id, Producto producto) {
        return repository.findById(id)
                .map(productoExistente -> {
                    productoExistente.setNombre(producto.getNombre());
                    productoExistente.setPrecio(producto.getPrecio());
                    productoExistente.setStock(producto.getStock());
                    productoExistente.setCategoria(producto.getCategoria());
                    productoExistente.setEstado(producto.getEstado());
                    return repository.save(productoExistente);
                }).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<Producto> getProducto(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Producto> getProductos() {
        return repository.findAll();
    }
}

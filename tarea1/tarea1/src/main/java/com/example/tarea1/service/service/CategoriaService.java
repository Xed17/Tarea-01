package com.example.tarea1.service.service;

import com.example.tarea1.entity.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaService {
    Categoria create(Categoria categoria);
    Categoria update(Long id, Categoria categoria);
    void delete(Long id);
    Optional<Categoria> getCategoria(Long id);
    List<Categoria> getCategorias();
}

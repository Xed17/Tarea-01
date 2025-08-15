package com.example.tarea1.service.impl;

import com.example.tarea1.entity.Categoria;
import com.example.tarea1.repository.CategoriaRepository;
import com.example.tarea1.service.service.CategoriaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaServiceImpl implements CategoriaService {
    private final CategoriaRepository repository;

    public CategoriaServiceImpl(CategoriaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Categoria create(Categoria categoria) {
        return repository.save(categoria);
    }

    @Override
    public Categoria update(Long id, Categoria categoria) {
        return repository.findById(id)
                .map(categoriaExistente -> {
                    categoriaExistente.setDescripcion(categoria.getDescripcion());
                    return repository.save(categoriaExistente);
                }).orElseThrow(() -> new RuntimeException("Categoria no encontrado"));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<Categoria> getCategoria(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Categoria> getCategorias() {
        return repository.findAll();
    }
}

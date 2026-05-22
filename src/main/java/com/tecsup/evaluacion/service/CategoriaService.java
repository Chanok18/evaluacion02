package com.tecsup.evaluacion.service;

import com.tecsup.evaluacion.exception.ResourceNotFoundException;
import com.tecsup.evaluacion.model.Categoria;
import com.tecsup.evaluacion.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repo;

    public List<Categoria> listar() { return repo.findAll(); }

    public Categoria obtener(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));
    }

    public Categoria guardar(Categoria c) { return repo.save(c); }

    public Categoria actualizar(Long id, Categoria c) {
        Categoria existente = obtener(id);
        existente.setNombre(c.getNombre());
        return repo.save(existente);
    }

    public void eliminar(Long id) {
        obtener(id);
        repo.deleteById(id);
    }
}

package com.tecsup.evaluacion.service;

import com.tecsup.evaluacion.dto.ProductoDTO;
import com.tecsup.evaluacion.exception.ResourceNotFoundException;
import com.tecsup.evaluacion.model.Producto;
import com.tecsup.evaluacion.repository.CategoriaRepository;
import com.tecsup.evaluacion.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    @Autowired private ProductoRepository repo;
    @Autowired private CategoriaRepository categoriaRepo;

    public List<Producto> listar() { return repo.findAll(); }

    public Producto obtener(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
    }

    public Producto guardar(ProductoDTO dto) {
        Producto p = new Producto();
        p.setNombre(dto.getNombre());
        p.setDescripcion(dto.getDescripcion());
        p.setPrecio(dto.getPrecio());
        p.setStock(dto.getStock());
        p.setCategoria(categoriaRepo.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada")));
        return repo.save(p);
    }

    public Producto actualizar(Long id, ProductoDTO dto) {
        Producto existente = obtener(id);
        existente.setNombre(dto.getNombre());
        existente.setDescripcion(dto.getDescripcion());
        existente.setPrecio(dto.getPrecio());
        existente.setStock(dto.getStock());
        existente.setCategoria(categoriaRepo.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada")));
        return repo.save(existente);
    }

    public void eliminar(Long id) {
        obtener(id);
        repo.deleteById(id);
    }
}
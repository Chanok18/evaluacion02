package com.tecsup.evaluacion.repository;

// CategoriaRepository.java
import com.tecsup.evaluacion.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {}

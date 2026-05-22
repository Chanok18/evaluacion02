package com.tecsup.evaluacion.repository;

// ProductoRepository.java
import com.tecsup.evaluacion.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductoRepository extends JpaRepository<Producto, Long> {}

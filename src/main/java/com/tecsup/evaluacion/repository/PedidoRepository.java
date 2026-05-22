package com.tecsup.evaluacion.repository;

// PedidoRepository.java
import com.tecsup.evaluacion.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PedidoRepository extends JpaRepository<Pedido, Long> {}

package com.tecsup.evaluacion.repository;

// ClienteRepository.java
import com.tecsup.evaluacion.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByCorreo(String correo);
}

package com.tecsup.evaluacion.repository;

// AuditoriaRepository.java
import com.tecsup.evaluacion.model.AuditoriaLog;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AuditoriaRepository extends JpaRepository<AuditoriaLog, Long> {}

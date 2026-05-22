package com.tecsup.evaluacion.service;

import com.tecsup.evaluacion.model.AuditoriaLog;
import com.tecsup.evaluacion.repository.AuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuditoriaService {

    @Autowired
    private AuditoriaRepository repo;

    public void registrar(String accion, String metodo, String usuario) {
        repo.save(new AuditoriaLog(accion, metodo, usuario));
    }
}

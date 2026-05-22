package com.tecsup.evaluacion.service;

import com.tecsup.evaluacion.dto.ClienteDTO;
import com.tecsup.evaluacion.exception.ResourceNotFoundException;
import com.tecsup.evaluacion.model.Cliente;
import com.tecsup.evaluacion.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repo;

    public List<Cliente> listar() { return repo.findAll(); }

    public Cliente obtener(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
    }

    public Cliente guardar(ClienteDTO dto) {
        Cliente c = new Cliente();
        c.setNombres(dto.getNombres());
        c.setApellidos(dto.getApellidos());
        c.setCorreo(dto.getCorreo());
        c.setTelefono(dto.getTelefono());
        c.setDireccion(dto.getDireccion());
        return repo.save(c);
    }

    public Cliente actualizar(Long id, ClienteDTO dto) {
        Cliente existente = obtener(id);
        existente.setNombres(dto.getNombres());
        existente.setApellidos(dto.getApellidos());
        existente.setCorreo(dto.getCorreo());
        existente.setTelefono(dto.getTelefono());
        existente.setDireccion(dto.getDireccion());
        return repo.save(existente);
    }

    public void eliminar(Long id) {
        obtener(id);
        repo.deleteById(id);
    }
}
package com.tecsup.evaluacion.service;

import com.tecsup.evaluacion.dto.PedidoDTO;
import com.tecsup.evaluacion.exception.ResourceNotFoundException;
import com.tecsup.evaluacion.exception.StockInsuficienteException;
import com.tecsup.evaluacion.model.*;
import com.tecsup.evaluacion.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    @Autowired private PedidoRepository pedidoRepo;
    @Autowired private ClienteRepository clienteRepo;
    @Autowired private ProductoRepository productoRepo;

    public List<Pedido> listar() { return pedidoRepo.findAll(); }

    public Pedido obtener(Long id) {
        return pedidoRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado"));
    }

    public Pedido registrar(PedidoDTO dto) {
        Cliente cliente = clienteRepo.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));

        if (dto.getDetalles() == null || dto.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("El pedido debe tener al menos un producto");
        }

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setFecha(LocalDate.now());

        List<DetallePedido> detalles = new ArrayList<>();
        double total = 0;

        for (PedidoDTO.DetalleDTO d : dto.getDetalles()) {
            Producto p = productoRepo.findById(d.getProductoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

            if (p.getStock() < d.getCantidad()) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para: " + p.getNombre()
                );
            }

            // Disminuir stock
            p.setStock(p.getStock() - d.getCantidad());
            productoRepo.save(p);

            double subtotal = p.getPrecio() * d.getCantidad();
            total += subtotal;

            DetallePedido detalle = new DetallePedido();
            detalle.setCantidad(d.getCantidad());
            detalle.setSubtotal(subtotal);
            detalle.setProducto(p);
            detalle.setPedido(pedido);
            detalles.add(detalle);
        }

        pedido.setTotal(total);
        pedido.setDetalles(detalles);
        return pedidoRepo.save(pedido);
    }

    public void eliminar(Long id) {
        obtener(id);
        pedidoRepo.deleteById(id);
    }
}

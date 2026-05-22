package com.tecsup.evaluacion.apect;

import com.tecsup.evaluacion.service.AuditoriaService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditoriaAspect {

    @Autowired
    private AuditoriaService auditoriaService;

    @AfterReturning("execution(* com.tecsup.service.ClienteService.guardar(..))")
    public void auditarCrearCliente(JoinPoint jp) {
        auditoriaService.registrar("CREAR_CLIENTE", jp.getSignature().getName(), "admin");
    }

    @AfterReturning("execution(* com.tecsup.service.ProductoService.guardar(..))")
    public void auditarCrearProducto(JoinPoint jp) {
        auditoriaService.registrar("CREAR_PRODUCTO", jp.getSignature().getName(), "admin");
    }

    @AfterReturning("execution(* com.tecsup.service.PedidoService.registrar(..))")
    public void auditarRegistrarPedido(JoinPoint jp) {
        auditoriaService.registrar("REGISTRAR_PEDIDO", jp.getSignature().getName(), "admin");
    }

    @AfterReturning("execution(* com.tecsup.service.*.eliminar(..))")
    public void auditarEliminar(JoinPoint jp) {
        auditoriaService.registrar("ELIMINAR", jp.getSignature().getName(), "admin");
    }
}

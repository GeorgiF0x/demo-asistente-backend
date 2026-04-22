package com.demo.asistente.controller;

import com.demo.asistente.data.DemoData;
import com.demo.asistente.model.PedidoItemDetalle;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final DemoData data;

    public PedidoController(DemoData data) {
        this.data = data;
    }

    @GetMapping("/{id}")
    public List<PedidoItemDetalle> detalle(@PathVariable long id) {
        return data.getDetallePedido(id);
    }
}

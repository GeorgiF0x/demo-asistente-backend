package com.demo.asistente.controller;

import com.demo.asistente.data.DemoData;
import com.demo.asistente.model.Cliente;
import com.demo.asistente.model.Pedido;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final DemoData data;

    public ClienteController(DemoData data) {
        this.data = data;
    }

    @GetMapping
    public List<Cliente> buscar(@RequestParam(required = false) String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return data.buscarClientePorNombre("");
        }
        return data.buscarClientePorNombre(nombre);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> getById(@PathVariable long id) {
        return data.getCliente(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/pedidos")
    public List<Pedido> pedidosDelCliente(@PathVariable long id) {
        return data.getPedidosPorCliente(id);
    }
}

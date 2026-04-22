package com.demo.asistente.controller;

import com.demo.asistente.data.DemoData;
import com.demo.asistente.model.VentasTotales;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    private final DemoData data;

    public VentaController(DemoData data) {
        this.data = data;
    }

    @GetMapping("/totales")
    public VentasTotales totales() {
        return data.ventasTotales();
    }
}

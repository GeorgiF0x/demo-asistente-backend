package com.demo.asistente.controller;

import com.demo.asistente.data.DemoData;
import com.demo.asistente.model.Producto;
import com.demo.asistente.model.ProductoVendido;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final DemoData data;

    public ProductoController(DemoData data) {
        this.data = data;
    }

    @GetMapping
    public List<Producto> listar() {
        return data.listarProductos();
    }

    @GetMapping("/mas-vendidos")
    public List<ProductoVendido> masVendidos(@RequestParam(defaultValue = "5") int limite) {
        return data.productosMasVendidos(limite);
    }
}

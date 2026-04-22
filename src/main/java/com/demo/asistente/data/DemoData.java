package com.demo.asistente.data;

import com.demo.asistente.model.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Almacén en memoria con los mismos datos que el seed de SQLite.
 * Así, cambiar entre tools.js (SQLite) y tools.spring.js (este backend)
 * devuelve exactamente los mismos resultados.
 */
@Component
public class DemoData {

    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Producto> productos = new ArrayList<>();
    private final List<Pedido> pedidos = new ArrayList<>();
    private final List<PedidoItem> pedidoItems = new ArrayList<>();

    public DemoData() {
        String now = LocalDateTime.now().toString();

        clientes.add(new Cliente(1, "Juan Pérez", "juan@example.com"));
        clientes.add(new Cliente(2, "Ana López", "ana@example.com"));
        clientes.add(new Cliente(3, "Carlos Ruiz", "carlos@example.com"));

        productos.add(new Producto(1, "Teclado mecánico", 89.90, 25));
        productos.add(new Producto(2, "Ratón inalámbrico", 34.50, 40));
        productos.add(new Producto(3, "Monitor 27\"", 299.00, 10));
        productos.add(new Producto(4, "Auriculares USB", 59.00, 60));

        pedidos.add(new Pedido(1, 1, now, 124.40));
        pedidos.add(new Pedido(2, 1, now, 299.00));
        pedidos.add(new Pedido(3, 2, now, 93.50));

        pedidoItems.add(new PedidoItem(1, 1, 1, 1, 89.90));
        pedidoItems.add(new PedidoItem(2, 1, 2, 1, 34.50));
        pedidoItems.add(new PedidoItem(3, 2, 3, 1, 299.00));
        pedidoItems.add(new PedidoItem(4, 3, 2, 1, 34.50));
        pedidoItems.add(new PedidoItem(5, 3, 4, 1, 59.00));
    }

    public List<Producto> listarProductos() {
        return productos.stream()
                .sorted(Comparator.comparing(Producto::nombre))
                .toList();
    }

    public List<Cliente> buscarClientePorNombre(String nombre) {
        if (nombre == null) return List.of();
        String q = nombre.toLowerCase();
        return clientes.stream()
                .filter(c -> c.nombre().toLowerCase().contains(q))
                .toList();
    }

    public Optional<Cliente> getCliente(long id) {
        return clientes.stream().filter(c -> c.id() == id).findFirst();
    }

    public List<Pedido> getPedidosPorCliente(long clienteId) {
        return pedidos.stream()
                .filter(p -> p.clienteId() == clienteId)
                .sorted(Comparator.comparing(Pedido::fecha).reversed())
                .toList();
    }

    public List<PedidoItemDetalle> getDetallePedido(long pedidoId) {
        return pedidoItems.stream()
                .filter(it -> it.pedidoId() == pedidoId)
                .map(it -> {
                    String nombreProducto = productos.stream()
                            .filter(p -> p.id() == it.productoId())
                            .map(Producto::nombre)
                            .findFirst()
                            .orElse("?");
                    return new PedidoItemDetalle(it.cantidad(), it.precioUnitario(), nombreProducto);
                })
                .toList();
    }

    public List<ProductoVendido> productosMasVendidos(int limite) {
        Map<Long, Long> unidadesPorProducto = pedidoItems.stream()
                .collect(Collectors.groupingBy(
                        PedidoItem::productoId,
                        Collectors.summingLong(PedidoItem::cantidad)
                ));

        return unidadesPorProducto.entrySet().stream()
                .map(e -> {
                    String nombre = productos.stream()
                            .filter(p -> p.id() == e.getKey())
                            .map(Producto::nombre)
                            .findFirst()
                            .orElse("?");
                    return new ProductoVendido(nombre, e.getValue());
                })
                .sorted(Comparator.comparingLong(ProductoVendido::unidades).reversed())
                .limit(limite)
                .toList();
    }

    public VentasTotales ventasTotales() {
        double total = pedidos.stream().mapToDouble(Pedido::total).sum();
        return new VentasTotales(Math.round(total * 100.0) / 100.0);
    }
}

package com.demo.asistente.model;

public record PedidoItem(long id, long pedidoId, long productoId, int cantidad, double precioUnitario) {}

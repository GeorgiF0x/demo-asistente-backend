package com.demo.asistente.model;

public record Pedido(long id, long clienteId, String fecha, double total) {}

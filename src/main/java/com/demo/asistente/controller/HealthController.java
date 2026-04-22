package com.demo.asistente.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

/**
 * Endpoints de salud/estado para plataformas de despliegue (Railway, Render,
 * Fly.io, etc.) que hacen pings periódicos para saber si el servicio está vivo.
 */
@RestController
@RequestMapping("/api")
public class HealthController {

    private final Instant startedAt = Instant.now();

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
                "status", "UP",
                "service", "asistente-backend",
                "timestamp", Instant.now().toString()
        );
    }

    @GetMapping("/status")
    public Map<String, Object> status() {
        long uptimeSeconds = Instant.now().getEpochSecond() - startedAt.getEpochSecond();
        return Map.of(
                "status", "UP",
                "service", "asistente-backend",
                "startedAt", startedAt.toString(),
                "uptimeSeconds", uptimeSeconds,
                "javaVersion", System.getProperty("java.version"),
                "timestamp", Instant.now().toString()
        );
    }
}

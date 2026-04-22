# asistente-backend

Mock REST API para la demo del asistente LLM del curso. Spring Boot 3.3 + Java 17,
datos en memoria (sin BD, sin JPA). Pensado para desplegar en Railway / Render /
Fly.io y validar que una API Spring se puede hostear sin drama.

## Endpoints

### Salud / estado
- `GET /api/health` — healthcheck simple (status UP).
- `GET /api/status` — uptime, versión de Java, timestamp inicial.

### Datos de ejemplo (mini e-commerce)
- `GET /api/productos` — lista de productos.
- `GET /api/productos/mas-vendidos?limite=N` — top N productos por unidades.
- `GET /api/clientes?nombre=X` — busca clientes por nombre parcial.
- `GET /api/clientes/{id}` — cliente por id.
- `GET /api/clientes/{id}/pedidos` — pedidos de un cliente.
- `GET /api/pedidos/{id}` — líneas de un pedido.
- `GET /api/ventas/totales` — suma facturada total.

## Arranque local

```bash
mvn spring-boot:run
```

Escucha en `http://localhost:8080`. Prueba rápido:

```bash
curl http://localhost:8080/api/health
curl http://localhost:8080/api/productos
```

## Despliegue en Railway

1. Sube este repo a GitHub.
2. Entra en [railway.app](https://railway.app), conecta tu cuenta de GitHub y crea
   un nuevo servicio desde el repo.
3. Railway detecta automáticamente Maven + Spring Boot vía Nixpacks. No hace falta
   configurar nada.
4. Railway inyecta la variable `PORT` en runtime. El `application.properties` ya
   lo tiene en cuenta: `server.port=${PORT:8080}`.
5. Cuando termine el build, tu servicio tendrá una URL del tipo
   `https://asistente-backend-production.up.railway.app`. Prueba:

   ```bash
   curl https://TU-URL.up.railway.app/api/health
   ```

## Estructura

```
src/main/java/com/demo/asistente/
├── Application.java
├── model/                         # records: Producto, Cliente, Pedido, PedidoItem, ...
├── data/DemoData.java             # datos en memoria (seed hardcodeado)
└── controller/
    ├── HealthController.java      # /api/health, /api/status
    ├── ProductoController.java
    ├── ClienteController.java
    ├── PedidoController.java
    └── VentaController.java
```

## Contexto

Este backend es el "Modo 2" de la [demo del asistente LLM](../README.md) del curso.
En esa demo, un frontend Astro con chat consume estos endpoints mediante el
patrón de **tool calling** de OpenAI.

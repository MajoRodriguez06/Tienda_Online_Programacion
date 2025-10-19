# Tienda Online - Taller JPA Relaciones

Proyecto mínimo para el taller "Relaciones en JPA con Spring Data" — contiene:
- Entidades: Cliente, Direccion, Pedido, Producto, ItemPedido, Categoria
- Repositorios, Servicio con reglas básicas, Controlador REST
- H2 en memoria por defecto

Cómo correr:
1. Tener Java 17 y Maven instalados.
2. `mvn spring-boot:run`
3. H2 Console: http://localhost:8080/h2-console (jdbc: h2 url en application.properties)

Endpoints principales:
- POST /api/clientes  -> crear cliente (incluye direccion en JSON)
- POST /api/productos -> crear producto
- POST /api/productos/{id}/categorias -> asignar lista de nombres de categorias
- POST /api/clientes/{clienteId}/pedidos -> crear pedido con items (JSON list)
- GET  /api/pedidos/{id} -> ver pedido con items (DTO)
- GET  /api/productos?categoria=Nombre&page=0&size=5 -> filtrar + paginar
- PUT  /api/pedidos/{id}/estado?valor=ENVIADO -> cambiar estado

Nota: Es ejemplo didáctico, faltan validaciones exhaustivas y manejo de errores detallado.

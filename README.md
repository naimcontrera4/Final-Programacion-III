# BiblioExpress - Examen Final Práctico 01 (Programación III)

API REST en **Java 17**, **Spring Boot 3** y **Lombok**, con persistencia 100% en memoria (sin JPA ni bases de datos) y código imperativo limpio (sin lambdas, streams ni `Optional`).

## Requisitos por unidad
- **Unidad 1 (POO):** Herencia (`Material` -> `Libro`, `Revista`; `Socio` -> `SocioRegular`, `SocioPremium`), polimorfismo (`aplicarBeneficio`) e interfaz (`MultaStrategy`).
- **Unidad 2 (Capas y validaciones iterativas):** Separación en `controller`, `service`, `repository`, `model`, `dto` y `strategy`. No se exponen entidades directamente. Validaciones iterativas con ciclos `for` e `if`.
- **Unidad 3 (Patrón Strategy):** `MultaStrategy` con `MultaNormal` ($100/día), `MultaCampania` ($60/día) y `MultaFinDeSemana` (+$200 al total), inyectadas con `@Component` en `PrestamoService`.
- **Unidad 4 (Estructuras de datos):** `HashMap` en repositorios, estrategias y préstamos activos; `HashSet` para depurar DNIs duplicados en una sola pasada O(n).

## Ejecución
```bash
mvn spring-boot:run
```
La aplicación inicia por defecto en `http://localhost:8080`.

## Endpoints
- `GET /api/materiales/disponibles`
- `POST /api/prestamos/prestar`
- `POST /api/prestamos/devolver`
- `POST /api/socios/depurar-duplicados`

## Pruebas y Evidencias
- **Colección de Postman:** [`BiblioExpress.postman_collection.json`](BiblioExpress.postman_collection.json)
- **Evidencias con capturas:** [`EVIDENCIAS.md`](EVIDENCIAS.md)

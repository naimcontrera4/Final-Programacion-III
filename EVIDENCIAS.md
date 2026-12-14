# Evidencias de Pruebas - BiblioExpress

Documento de evidencias funcionales correspondiente al **Examen Final Práctico 01 - BiblioExpress** (Programación III), ejecutado localmente con **Spring Boot 3.3.5** y probado mediante **Postman** (Desktop Agent) contra `http://localhost:8080`.

---

## 1. Ejecución local del servidor

Aplicación iniciada desde `BiblioExpressApplication` en el puerto `8080` con persistencia 100% en memoria (sin bases de datos ni JPA):

* **Tomcat inicializado:** puerto `8080 (http)`
* **Estado:** `Started BiblioExpressApplication` y `DispatcherServlet` inicializado correctamente.

![Ejecución local Spring Boot](evidencias/01-consola-springboot.png)

---

## 2. Consulta de materiales disponibles (`GET /api/materiales/disponibles`)

Verifica la carga inicial en memoria dentro de `MaterialRepository` (`HashMap`) y el cumplimiento de la separación por capas: la API devuelve objetos `MaterialDTO` (sin exponer entidades del modelo), mostrando `autor` en los libros y `numeroEdicion` en las revistas.

* **Estado HTTP:** `200 OK`
* **Resultado:** 5 materiales disponibles (`LIB-001`, `LIB-002`, `LIB-003`, `REV-001`, `REV-002`).

![GET Materiales Disponibles](evidencias/02-get-materiales-disponibles.png)

---

## 3. Préstamo de libro a Socio Premium (`POST /api/prestamos/prestar`)

Se registra el préstamo del libro `LIB-001` (*Clean Code*) al socio ID `3` (*Lucas Fernandez*, `SocioPremium`).

* **Body enviado:**
```json
{
  "codigoMaterial": "LIB-001",
  "socioId": 3
}
```
* **Estado HTTP:** `200 OK`
* **Resultado:** El préstamo se registra en memoria y el estado del material pasa a `"disponible": false`.

![POST Prestar Libro - Socio Premium](evidencias/03-post-prestar-libro-premium.png)

---

## 4. Validación de negocio: intento de préstamo duplicado (`400 Bad Request`)

Al intentar prestar nuevamente `LIB-001` mientras ya tiene un préstamo activo, el servicio rechaza la operación y el controlador responde con un error controlado.

* **Estado HTTP:** `400 Bad Request`
* **Resultado:** `{"error": "El material ya se encuentra prestado."}`

![POST Prestar Libro - Error 400](evidencias/04-post-prestar-error-400.png)

---

## 5. Devolución con estrategia `FIN_DE_SEMANA` y beneficio Premium (`POST /api/prestamos/devolver`)

Demuestra el **Patrón Strategy** (`MultaFinDeSemana`) combinado con **polimorfismo** (`SocioPremium.aplicarBeneficio`, 50% de descuento).

* **Body enviado:**
```json
{
  "codigoMaterial": "LIB-001",
  "socioId": 3,
  "diasAtraso": 3,
  "tipoMulta": "FIN_DE_SEMANA"
}
```
* **Cálculo verificado:**
  * **Multa base (`FIN_DE_SEMANA`):** `(3 días × $100) + $200 = $500.0`
  * **Multa final (`SocioPremium`, 50%):** `$500.0 × 0.50 = $250.0`
* **Estado HTTP:** `200 OK`

![POST Devolver Libro - Premium + FIN_DE_SEMANA](evidencias/05-post-devolver-libro-fin-de-semana.png)

---

## 6. Préstamo de revista a Socio Regular (`POST /api/prestamos/prestar`)

Se registra el préstamo de la revista `REV-001` (*National Geographic*) al socio ID `1` (*Juan Perez*, `SocioRegular`).

* **Body enviado:**
```json
{
  "codigoMaterial": "REV-001",
  "socioId": 1
}
```
* **Estado HTTP:** `200 OK`
* **Resultado:** `"disponible": false` para `REV-001`.

![POST Prestar Revista - Socio Regular](evidencias/06-post-prestar-revista-regular.png)

---

## 7. Devolución con estrategia `CAMPANIA` y Socio Regular (`POST /api/prestamos/devolver`)

Demuestra el intercambio dinámico de estrategia (`MultaCampania`: $60 por día) junto con el comportamiento polimórfico de `SocioRegular` (sin descuento).

* **Body enviado:**
```json
{
  "codigoMaterial": "REV-001",
  "socioId": 1,
  "diasAtraso": 4,
  "tipoMulta": "CAMPANIA"
}
```
* **Cálculo verificado:**
  * **Multa base (`CAMPANIA`):** `4 días × $60 = $240.0`
  * **Multa final (`SocioRegular`, sin descuento):** `$240.0`
* **Estado HTTP:** `200 OK`

![POST Devolver Revista - Regular + CAMPANIA](evidencias/07-post-devolver-revista-campania.png)

---

## 8. Depuración de DNIs duplicados en O(n) (`POST /api/socios/depurar-duplicados`)

Verifica la **Unidad 4** mediante el uso de `HashSet` en una sola pasada iterativa para validar y eliminar DNIs repetidos manteniendo el orden de aparición.

* **Body enviado:**
```json
{
  "dnis": ["40123456", "38999111", "40123456", "42555888", "38999111"]
}
```
* **Estado HTTP:** `200 OK`
* **Resultado:** `totalRecibidos: 5`, `totalUnicos: 3`, `dnisUnicos: ["40123456", "38999111", "42555888"]`.

![POST Depurar DNIs Duplicados](evidencias/08-post-depurar-dnis.png)
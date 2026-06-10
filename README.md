# Petstore Exam - Spring Boot

API REST que consume la API pública de [Petstore Swagger](https://petstore.swagger.io/) y expone dos endpoints propios.

## Requisitos

- Java 25
- Gradle (incluido el wrapper `gradlew`)

## Cómo correr el proyecto

```bash
./gradlew bootRun
```

La app levanta en `http://localhost:8080`.

## Endpoints

### GET /api/pet/{petId}

Consulta un pet en Petstore por id y regresa solo `id`, `name` y `status`.

```bash
curl http://localhost:8080/api/pet/10
```

Respuesta:
```json
{"id":10,"name":"Tyrannosaurus","status":"available"}
```

### POST /api/pet

Recibe `id`, `status`, `name` y regresa una "transacción" creada con `transactionId` (UUID) y `dateCreated`.

```bash
curl -X POST http://localhost:8080/api/pet \
  -H "Content-Type: application/json" \
  -d '{"id":123,"status":"available","name":"Firulais"}'
```

Respuesta:
```json
{"transactionId":"...","dateCreated":"...","status":"available","name":"Firulais"}
```

## Documentación Swagger

Una vez corriendo, disponible en:

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Estructura del proyecto

```
src/main/java/com/example/exam/
├── controller/   -> endpoints REST
├── service/      -> lógica de negocio
├── client/       -> cliente HTTP hacia Petstore
└── model/        -> records (DTOs)
```

# crediya-autenticacion-ms

Microservicio de usuarios construido con **Arquitectura Hexagonal / Clean Architecture**
usando el Scaffold de Bancolombia. Proyecto de práctica del Bootcamp Power Up Java (Pragma).

## Tecnologías
Java 21 · Spring Boot 4 · Gradle · Spring Data JPA · H2 · Lombok · MapStruct · JUnit 5 · Mockito

## Arquitectura

| Capa | Módulo | Contenido |
|------|--------|-----------|
| Dominio | `domain/model` | Entidad `Usuario` y puerto `UsuarioRepository` |
| Dominio | `domain/usecase` | Casos de uso: crear, consultar, listar, editar, eliminar |
| Infraestructura | `infrastructure/driven-adapters/jpa-repository` | Adaptador JPA (H2) con MapStruct |
| Infraestructura | `infrastructure/entry-points/api-rest` | Controller REST, DTOs, manejo de errores |
| Aplicación | `applications/app-service` | Configuración y `MainApplication` |

Regla de dependencia: la infraestructura depende del dominio, nunca al revés.

## Ejecutar

```bash
./gradlew bootRun
```

API en `http://localhost:8080` · Consola H2 en `http://localhost:8080/h2`
(URL `jdbc:h2:mem:test`, usuario `sa`, sin contraseña).

## Endpoints

| Método | Ruta | Descripción | Respuesta |
|--------|------|-------------|-----------|
| POST | `/api/usuarios` | Crear usuario | 201 (400 datos inválidos, 409 correo repetido) |
| GET | `/api/usuarios` | Listar usuarios | 200 |
| GET | `/api/usuarios/{id}` | Consultar usuario | 200 (404 si no existe) |
| PUT | `/api/usuarios/{id}` | Editar usuario | 200 (404 si no existe) |
| DELETE | `/api/usuarios/{id}` | Eliminar usuario | 204 (404 si no existe) |

Ejemplo de cuerpo:

```json
{ "nombre": "Ana", "correo": "ana@mail.com" }
```

## Pruebas

- Unitarias: `./gradlew :usecase:test`
- Postman: importar `postman/crediya-usuarios.postman_collection.json` y ejecutar la colección.

## Autor
Davier Andrés Quinto Bejarano · SENA ADSO

## Evidencias

- Script de pruebas: [docs/evidencias/probar-api.sh](docs/evidencias/probar-api.sh)
- Resultados (9 pruebas): [docs/evidencias/resultados-pruebas.txt](docs/evidencias/resultados-pruebas.txt)
- Colección Postman: [postman/crediya-usuarios.postman_collection.json](postman/crediya-usuarios.postman_collection.json)

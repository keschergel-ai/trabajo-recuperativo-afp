# Sistema AFP - Trabajo Recuperativo Fullstack

Sistema basado en microservicios con Spring Boot para gestionar 
sucursales, afiliados y pensiones de una AFP.

## Microservicios

| Microservicio | Puerto | Descripción |
|---|---|---|
| ms-sucursal | 8081 | Gestiona las sucursales de la AFP |
| ms-afiliado | 8082 | Gestiona los afiliados |
| ms-pension | 8083 | Gestiona pensiones, consume ms-sucursal y ms-afiliado |

## Tecnologías
- Java 17
- Spring Boot 3.3.6
- Spring Data JPA
- OpenFeign (comunicación entre microservicios)
- MySQL (Laragon)
- Lombok

## Base de datos
- Nombre: `db_trabajo`
- Cada microservicio carga 3 registros iniciales con CommandLineRunner

## Endpoint destacado

GET http://localhost:8083/api/v1/pensiones/1/detalle


Integra datos de los 3 microservicios en una sola respuesta.

## Autor
Kevin Schergel

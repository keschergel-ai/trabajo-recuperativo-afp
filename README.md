# Sistema AFP - Trabajo Recuperativo Fullstack
## DSY1103 - Desarrollo FullStack I | Duoc UC

Este proyecto consiste en un ecosistema distribuido de microservicios desarrollado 
con Spring Boot 3.3.6 y Java 17, disenado para gestionar el ciclo de pensiones de 
una AFP. Cada microservicio es dueno absoluto de sus datos, implementando el patron 
de Base de Datos por Microservicio mediante un esquema compartido en MySQL (Laragon).

---

## Arquitectura de la Solucion

Los componentes se comunican entre si de manera sincrona utilizando Spring Cloud OpenFeign:

- ms-sucursal (Puerto 8081): Administra las sucursales de la AFP. Persiste en la base de datos db_trabajo.
- ms-afiliado (Puerto 8082): Gestiona los registros de afiliados. Persiste en la base de datos db_trabajo.
- ms-pension (Puerto 8083): Orquesta la logica central del negocio. Consume los datos de los servicios anteriores mediante FeignClients para validar existencias y consolidar informacion. Persiste en la base de datos db_trabajo.

---

## Tecnologias Utilizadas

- Java 17 (LTS)
- Spring Boot 3.3.6
- Spring Data JPA / Hibernate (Capa de persistencia)
- Spring Cloud OpenFeign (Comunicacion inter-servicio)
- MySQL 8.4 (Motor de base de datos con Laragon)
- Lombok (Generacion automatica de codigo)
- Mapper Manual (Conversion manual entre Entidad y DTO)
- CommandLineRunner (Carga de datos iniciales)

---

## Patrones Implementados

- Patron CSR: Controller, Service, Repository con separacion estricta de responsabilidades
- DTO de entrada y salida independientes
- GlobalExceptionHandler con @RestControllerAdvice
- Logs con SLF4J en todas las operaciones del Service
- ResponseEntity con codigos HTTP correctos

---

## Requisitos y Configuracion de Base de Datos

El sistema requiere que el servidor MySQL de Laragon este activo. 
Es obligatorio que exista el siguiente esquema en HeidiSQL:

```sql
CREATE DATABASE db_trabajo;
```

---

## Pasos para Iniciar el Ecosistema

Para asegurar la correcta resolucion de las peticiones cruzadas a traves de FeignClients,
debes levantar los proyectos en este orden secuencial dentro de IntelliJ IDEA:

1. Levantar ms-sucursal (Puerto 8081):
   - Abre el proyecto, localiza MsSucursalApplication.java y dale Run
   - Espera a que la consola confirme que esta corriendo en el puerto 8081

2. Levantar ms-afiliado (Puerto 8082):
   - Abre el proyecto, localiza MsAfiliadoApplication.java y dale Run
   - Espera a que la consola confirme su ejecucion en el puerto 8082

3. Levantar ms-pension (Puerto 8083):
   - Abre el proyecto, localiza MsPensionApplication.java y dale Run
   - Nota: Este servicio cuenta con un CommandLineRunner (PensionRunner) que insertara
     de forma automatica 3 pensiones iniciales si la base de datos esta vacia

---

## Catalogo de Endpoints

### Microservicio de Sucursales (Puerto 8081)

- Listar todas las sucursales:
  - Metodo: GET
  - URL: http://localhost:8081/api/v1/sucursales

- Obtener sucursal por ID:
  - Metodo: GET
  - URL: http://localhost:8081/api/v1/sucursales/{id}

- Registrar nueva sucursal:
  - Metodo: POST
  - URL: http://localhost:8081/api/v1/sucursales
  - Body (json):
```json
{
  "nombre": "Sucursal Las Condes",
  "cantidadEmpleados": 35,
  "fechaApertura": "2018-03-15"
}
```

- Eliminar sucursal:
  - Metodo: DELETE
  - URL: http://localhost:8081/api/v1/sucursales/{id}

---

### Microservicio de Afiliados (Puerto 8082)

- Listar todos los afiliados:
  - Metodo: GET
  - URL: http://localhost:8082/api/v1/afiliados

- Obtener afiliado por ID:
  - Metodo: GET
  - URL: http://localhost:8082/api/v1/afiliados/{id}

- Registrar nuevo afiliado:
  - Metodo: POST
  - URL: http://localhost:8082/api/v1/afiliados
  - Body (json):
```json
{
  "nombre": "Carlos Fuentes",
  "porcentajeCotizacion": 10,
  "fechaAfiliacion": "2019-07-20"
}
```

- Eliminar afiliado:
  - Metodo: DELETE
  - URL: http://localhost:8082/api/v1/afiliados/{id}

---

### Microservicio de Pensiones (Puerto 8083)

- Listar todas las pensiones:
  - Metodo: GET
  - URL: http://localhost:8083/api/v1/pensiones

- Obtener pension por ID:
  - Metodo: GET
  - URL: http://localhost:8083/api/v1/pensiones/{id}

- Obtener detalle consolidado (consume ms-afiliado y ms-sucursal via FeignClient):
  - Metodo: GET
  - URL: http://localhost:8083/api/v1/pensiones/{id}/detalle
  - Respuesta ejemplo:
```json
{
  "id": 1,
  "montoPension": 450000,
  "tipoPension": "vejez",
  "fechaInicio": "2020-05-01",
  "nombreAfiliado": "Ana Martinez",
  "porcentajeCotizacion": 10,
  "nombreSucursal": "Sucursal Santiago Centro",
  "cantidadEmpleados": 45
}
```

- Registrar nueva pension:
  - Metodo: POST
  - URL: http://localhost:8083/api/v1/pensiones
  - Body (json):
```json
{
  "montoPension": 380000,
  "tipoPension": "invalidez",
  "fechaInicio": "2022-01-10",
  "afiliadoId": 1,
  "sucursalId": 1
}
```

- Eliminar pension:
  - Metodo: DELETE
  - URL: http://localhost:8083/api/v1/pensiones/{id}

---

## Autor

Kevin Schergel
Duoc UC
Carrera: Analisis de Sistemas
Asignatura: Desarrollo FullStack I - DSY1103

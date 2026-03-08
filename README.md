API Gestión de Pólizas

API REST desarrollada en Spring Boot para la gestión de pólizas de arrendamiento.  
Permite crear pólizas, gestionar riesgos asociados y realizar operaciones como renovación o cancelación.

La aplicación sigue una arquitectura por capas (Controller, Service, Repository).

Para simplificar la ejecución del proyecto se utiliza H2 Database en memoria, por lo que no es necesario instalar una base de datos externa.


Estructura del proyecto

El proyecto sigue una arquitectura por capas donde cada capa tiene una responsabilidad clara:

- controller → exposición de endpoints REST
- service → lógica de negocio
- repository → acceso a datos
- entity → modelos persistentes


Modelo de datos

Poliza

Campos principales:

- id
- tipo (INDIVIDUAL / COLECTIVA)
- estado (ACTIVA / CANCELADA / RENOVADA)
- canonMensual
- prima
- vigenciaMeses


Riesgo

Campos:

- id
- descripcion
- estado
- polizaId


Seguridad

Todos los endpoints requieren el siguiente header:

Content-Type: application/json
x-api-key: 123456


Endpoints principales

Listar pólizas

GET /polizas

Permite filtrar por tipo y estado.

Obtener riesgos de una póliza

GET /polizas/{id}/riesgos

Renovar póliza

POST /polizas/{id}/renovar

Cancelar póliza

POST /polizas/{id}/cancelar

Cuando una póliza se cancela también se cancelan todos los riesgos asociados.


Agregar riesgo a una póliza

POST /polizas/{id}/riesgos

Solo permitido para pólizas colectivas.


Cancelar riesgo

POST /riesgos/{id}/cancelar


Mock de integración con CORE

Se implementa un endpoint simple para simular el envío de eventos al sistema CORE.

POST /core-mock/evento


Cómo ejecutar el proyecto

Clonar el repositorio y ejecutar la aplicación con el comando mvn spring-boot:run

aqui podran ver las tablas http://localhost:8080/h2-console


Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok

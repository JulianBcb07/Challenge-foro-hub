# ForoHub - Challenge Alura Latam 🏛️

ForoHub es una API REST robusta desarrollada en Java utilizando el framework **Spring Boot**. El objetivo de este proyecto es replicar el funcionamiento a nivel back-end de un foro de discusión, donde los usuarios pueden crear, visualizar, actualizar y eliminar tópicos (CRUD).

Este proyecto forma parte del Challenge de la formación Java Orientado a Objetos de **Alura Latam**.

## 🛠️ Tecnologías Utilizadas

* **Java 21**: Lenguaje de programación principal.
* **Spring Boot 4.0.2**: Framework para la creación de la aplicación.
* **Spring Security**: Para el manejo de autenticación y autorización.
* **Auth0 JWT**: Implementación de JSON Web Tokens para seguridad.
* **Spring Data JPA**: Para la persistencia de datos y comunicación con la DB.
* **MySQL**: Sistema de gestión de base de datos relacional.
* **Lombok**: Para reducir el código repetitivo (Boilerplate).
* **Flyway / Hibernate**: Gestión de migraciones y mapeo objeto-relacional.
* **Maven**: Gestión de dependencias.

## 🔑 Características Principales

* **Autenticación Stateless**: Seguridad implementada mediante JWT para proteger los endpoints.
* **Operaciones CRUD**: Gestión completa de Tópicos (Título, Mensaje, Fecha, Status, Autor y Curso).
* **Validaciones de Negocio**: Control de integridad de datos y manejo de excepciones personalizadas.
* **Paginación y Ordenamiento**: Consultas optimizadas para grandes volúmenes de datos utilizando `Pageable`.

## 🚀 Instalación y Configuración

### Requisitos previos
* JDK 21 o superior.
* Maven instalado.
* Instancia de MySQL corriendo localmente.

### Configuración de Base de Datos
1. Crea una base de datos llamada `forohub` en tu servidor MySQL.
2. Configura las credenciales en el archivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forohub
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
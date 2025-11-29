#  API RESTful de Libros - Spring Boot

API RESTful completa para gestión de libros desarrollada con Spring Boot, Docker y MySQL.

## Características

-  CRUD completo de libros
-  Dockerizado y publicado en Docker Hub
-  Validaciones de datos
-  Pruebas Postman incluidas
-  Base de datos MySQL en contenedor

##  Tecnologías

- **Java 17**
- **Spring Boot 3.4.12**
- **MySQL 8.0**
- **Docker**
- **Spring Data JPA**

##  Prerrequisitos

- Docker instalado
- Git instalado
- Puertos 8001 y 3307 disponibles

##  Ejecución Rápida

### Opción 1: Desde Docker Hub
```bash
# Descargar imagen
docker pull kpgualotuna1/api-libros:1.0

# Crear red
docker network create red-backend

# Ejecutar MySQL
docker run -d --name mysql-sisdb2025 --network red-backend -p 3307:3306 \
  -e MYSQL_ROOT_PASSWORD=abcd -e MYSQL_DATABASE=sisdb2025 mysql:8.0

# Ejecutar API
docker run -d --name c-api-libros --network red-backend -p 8001:8001 \
  kpgualotuna1/api-libros:1.0
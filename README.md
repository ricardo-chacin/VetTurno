# VetTurno

## Descripción

VetTurno es un proyecto desarrollado en Java con Spring Boot para la Veterinaria Huellitas. Su objetivo es organizar digitalmente las citas veterinarias, facilitando el registro de propietarios, mascotas y veterinarios, y evitando cruces de horarios.

## Tecnologías

- Java 17
- Spring Boot 4.2.1
- Maven
- MySQL
- Spring Data JPA / Hibernate
- Spring Security

## Arquitectura

El proyecto está organizado en paquetes según sus responsabilidades: `model`, `repository`, `service`, `controller`, `dto`, `security`, `config` y `exception`.

## Cómo ejecutar

1. Tener instalado Java 17 y un servidor MySQL.
2. Crear una base de datos llamada `vetturno`.
3. Configurar las variables de entorno `DB_USER` y `DB_PASSWORD` con las credenciales locales de MySQL.
4. Abrir el proyecto en IntelliJ IDEA.
5. Ejecutar la clase `VetTurnoApplication` o utilizar el comando:

```text
.\mvnw.cmd spring-boot:run
```

## Estado del proyecto

En desarrollo. Se ha creado la estructura inicial y se ha comprobado el arranque de Spring Boot con conexión a MySQL.
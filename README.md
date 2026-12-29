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

### Requisitos previos

- Java JDK 17.
- MySQL instalado y en funcionamiento.
- IntelliJ IDEA o una terminal compatible.
- Maven Wrapper incluido en el proyecto.

### Configuración

1. Clonar el repositorio de VetTurno desde GitHub.
2. Crear en MySQL una base de datos llamada `vetturno`.
3. Configurar las siguientes variables de entorno:

| Variable | Descripción |
|---|---|
| `DB_USER` | Usuario de MySQL con acceso a `vetturno`. |
| `DB_PASSWORD` | Contraseña del usuario de MySQL. |
| `JWT_SECRET` | Clave secreta utilizada para firmar y validar tokens JWT. |

Las variables deben estar disponibles en el entorno desde el que se ejecuta la aplicación o Maven. No deben incluirse contraseñas ni claves reales en el repositorio.

### Compilación y ejecución

En Windows, abrir PowerShell desde la carpeta raíz del proyecto y ejecutar:

```powershell
.\mvnw.cmd clean package
```

Si el proceso finaliza correctamente, Maven mostrará `BUILD SUCCESS` y generará el archivo JAR en `target`.

Para iniciar la aplicación:

```powershell
.\mvnw.cmd spring-boot:run
```

También puede ejecutarse desde IntelliJ IDEA mediante la clase `VetTurnoApplication`, configurando previamente las variables de entorno.

### Verificación

Con VetTurno iniciado, abrir Swagger UI en el navegador y comprobar que se muestran los controladores de autenticación, propietarios, mascotas, veterinarios y citas.

Las operaciones protegidas requieren un JWT válido, que puede obtenerse mediante el endpoint de login y utilizarse con el botón **Authorize** de Swagger.
```text
.\mvnw.cmd spring-boot:run
```

## Estado del proyecto

VetTurno cuenta con una API REST funcional para la gestión
de propietarios, mascotas, veterinarios y citas.

Se han implementado persistencia con MySQL, validaciones,
manejo global de errores, autenticación JWT, control de
acceso mediante roles USER y ADMIN y documentación
interactiva con Swagger/OpenAPI.

Las Partes 1 a 6 están desarrolladas y publicadas.
La Parte 7 se encuentra en fase de documentación,
verificación y preparación de la entrega final.

## Evidencias - Parte 1

### Servidor y conexión a MySQL
![Servidor y conexión a MySQL](docs/evidencias/servidor.png)

### Arquitectura del proyecto
![Arquitectura](docs/evidencias/arquitectura.png)

## Explicación técnica - Parte 1

El archivo `pom.xml` administra las dependencias,
la versión de Java y la construcción del proyecto
mediante Maven.

La clase `VetTurnoApplication.java` contiene el método
principal que inicia la aplicación Spring Boot.

### Primer commit de VetTurno

[Ver primer commit en GitHub](86391f2db3e8b3542c4c7b8c027fd972baf398bc)

## Evidencias - Parte 2

### Tabla Propietarios en MySQL

![](docs/evidencias/tabla_propietarios.png)

### Relación Mascota y Propietario

![](docs/evidencias/relacion_mascota_propietario.png)

### Tabla Veterinarios en MySQL

![](docs/evidencias/tabla_veterinarios.png)

### Tabla Citas y relaciones en MySQL

![](docs/evidencias/tabla_citas.png)

### Verificación de repositorios JPA

![](docs/evidencias/repositorios_jpa.png)

### Verificación de claves foráneas de Cita

**Relación con Veterinario**

![](docs/evidencias/fk_cita_veterinario.png)

**Relación con Mascota**

![](docs/evidencias/fk_cita_mascota.png)

### Diagrama relacional de VetTurno

![](docs/evidencias/diagrama_relacional.png)

## Explicación técnica - Parte 2

**JPA:** es la especificación de Java que define cómo relacionar las clases con las tablas de una base de datos.

**Hibernate:** es la herramienta que implementa JPA y se encarga de realizar las operaciones de persistencia en MySQL.

**JpaRepository:** es una interfaz de Spring Data JPA que proporciona métodos para guardar, consultar y eliminar registros sin escribir manualmente las consultas SQL.

### Verificación de restricciones NOT NULL

![](docs/evidencias/restricciones_not_null.png)

### Prueba de persistencia de propietarios

Se realizó una petición POST a `/api/propietarios`,
obteniendo HTTP 201 Created. Se verificó el registro
generado en la tabla `propietarios` de MySQL.

![](docs/evidencias/post_propietario_mysql.png)

### Prueba GET de propietarios

Se realizó una petición GET a /api/propietarios
desde Postman, obteniendo HTTP 200 OK y los datos
del propietario registrado previamente.

![Prueba GET de propietarios](docs/evidencias/get_propietarios_postman.png)

### Pruebas de API REST - Mascotas

Se verificó el registro de mascotas mediante POST,
obteniendo HTTP 201 Created y asociando la mascota
con un propietario existente.

La persistencia se confirmó consultando la tabla
`mascotas` en MySQL.

También se comprobó el endpoint GET /api/mascotas,
obteniendo HTTP 200 OK.

![](docs/evidencias/post_mascota_postman.png)

![](docs/evidencias/mascota_mysql.png)

![](docs/evidencias/get_mascotas_postman.png)

### Pruebas de API REST - Veterinarios

Se verificó el registro de veterinarios mediante
POST, obteniendo HTTP 201 Created.

Se confirmó la persistencia en MySQL y se probó
GET /api/veterinarios, obteniendo HTTP 200 OK.

![](docs/evidencias/post_veterinario_postman.png)

![](docs/evidencias/veterinario_mysql.png)

![](docs/evidencias/get_veterinarios_postman.png)

### Persistencia después del reinicio

Se reinició VetTurno y se consultó nuevamente
GET /api/mascotas, obteniendo HTTP 200 OK.

La mascota Luna conservó su identificador y
su relación con el propietario.

![](docs/evidencias/persistencia_despues_reinicio.png)

### Parte 4 - Agenda de citas sin cruces

Se comprobó la creación de una cita futura mediante
POST /api/citas, obteniendo HTTP 201 Created.

![](docs/evidencias/post_cita_201.png)

Se verificó el rechazo de fechas pasadas (400)
y horarios duplicados para el mismo veterinario (409).

![](docs/evidencias/cita_fecha_pasada_400.png)

![](docs/evidencias/cita_horario_duplicado_409.png)

La consulta GET /api/citas/veterinario/1 permitió
consultar la agenda y comprobar la persistencia
después de reiniciar la aplicación.

![](docs/evidencias/get_citas_veterinario.png)

![](docs/evidencias/persistencia_cita_reinicio.png)

## Parte 5 — Seguridad JWT y roles

En esta etapa se implementó la autenticación de usuarios
mediante JWT, el almacenamiento seguro de contraseñas
con BCrypt y el control de acceso mediante los roles
USER y ADMIN.

### Evidencias

**1. Contraseña protegida con BCrypt**

![](docs/evidencias/parte5_hash_bcrypt.png)

**2. Inicio de sesión con JWT**

![](docs/evidencias/parte5_login_jwt.png)

**3. Acceso denegado al rol USER (403 Forbidden)**

![](docs/evidencias/parte5_user_403.png)

**4. Registro autorizado con ADMIN (201 Created)**

![](docs/evidencias/parte5_admin_201.png)

### Resultado

Se comprobó que el registro asigna automáticamente
el rol USER, que las contraseñas se almacenan mediante
BCrypt y que el login devuelve un JWT.

También se verificó que USER recibe HTTP 403 al
intentar registrar veterinarios, mientras que ADMIN
puede completar la operación con HTTP 201.

## Parte 6 — Validación de datos y manejo global de errores

En esta etapa se incorporaron validaciones mediante Jakarta Bean Validation y `@Valid` para evitar el procesamiento de solicitudes con información incorrecta. También se implementaron `ApiError` y `GlobalExceptionHandler` para ofrecer respuestas HTTP claras, uniformes y sin exponer información interna del sistema.

### Evidencias

**1. Validación de múltiples campos — HTTP 400**

Se enviaron datos inválidos al endpoint de propietarios. VetTurno respondió con tres mensajes de validación correspondientes al nombre, teléfono y correo electrónico.

![](docs/evidencias/parte6_validacion_400.png)

**2. Rechazo de horario duplicado — HTTP 400**

Se intentó registrar una cita en un horario previamente ocupado por el mismo veterinario. El sistema rechazó la solicitud y devolvió un mensaje explicativo mediante el formato `ApiError`.

![](docs/evidencias/parte6_horario_400.png)

**3. Verificación de relación inexistente en MySQL**

Se intentó registrar una mascota asociada al propietario con ID `999999`. La API respondió con HTTP 404 y posteriormente se comprobó en MySQL que no existían mascotas asociadas a ese identificador.

![](docs/evidencias/parte6_relacion_inexistente_mysql.png)

### Separación entre manejo de errores y seguridad

`GlobalExceptionHandler` centraliza las respuestas ante errores de validación, reglas de negocio y fallos inesperados. Sin embargo, no sustituye a Spring Security, porque no autentica usuarios ni determina sus permisos.

La seguridad JWT y los roles `USER` y `ADMIN` continúan controlando el acceso a los endpoints. El manejador global se encarga de presentar los errores correspondientes de forma comprensible, sin revelar trazas ni detalles internos.

### Resultado

Las pruebas realizadas confirmaron respuestas controladas para campos inválidos, horarios duplicados y relaciones inexistentes. También se verificó que una solicitud rechazada por una relación inexistente no generó registros asociados al identificador utilizado en MySQL.

El manejo genérico de errores HTTP 500 quedó implementado, pendiente de una prueba específica de funcionamiento.

### Parte 7 - Documentación y pruebas con Swagger/OpenAPI

Se integró Swagger/OpenAPI para documentar los endpoints
de VetTurno y comprobar la autenticación JWT.

**1. Swagger con autenticación JWT**

Se configuró el esquema Bearer JWT y el botón Authorize.

![](docs/evidencias/parte7_swagger_authorize.png)

**2. Endpoints públicos de autenticación**

Se verificó que registro y login aparecen sin candado
en Swagger, manteniendo su acceso público.

![](docs/evidencias/parte7_swagger_auth_publico.png)

**3. Creación de veterinario con ADMIN**

Se ejecutó POST /api/veterinarios con un JWT de ADMIN,
obteniendo HTTP 201 Created.

![](docs/evidencias/parte7_swagger_admin_201.png))

## Endpoints y permisos

| Método | Endpoint | Acceso |
|---|---|---|
| POST | `/api/auth/registro` | Público |
| POST | `/api/auth/login` | Público |
| GET | `/api/propietarios` | JWT válido |
| POST | `/api/propietarios` | JWT válido |
| GET | `/api/mascotas` | JWT válido |
| POST | `/api/mascotas` | JWT válido |
| GET | `/api/veterinarios` | JWT válido |
| POST | `/api/veterinarios` | ADMIN |
| GET | `/api/citas` | JWT válido |
| POST | `/api/citas` | JWT válido |
| GET | `/api/citas/veterinario/{veterinarioId}` | JWT válido |

Los endpoints protegidos utilizan autenticación Bearer JWT.
La creación de veterinarios está restringida al rol ADMIN.

### Empaquetado con Maven

Se ejecutó el comando `.\mvnw.cmd clean package`,
obteniendo `BUILD SUCCESS` después de configurar
las variables de entorno necesarias.

**1. Compilación y empaquetado exitosos**

![](docs/evidencias/parte7_maven_build_success.png)

**2. Archivo JAR generado**

Se verificó la creación del archivo
`Vetturno-0.0.1-SNAPSHOT.jar` en la carpeta `target`.

![](docs/evidencias/parte7_jar_generado.png)
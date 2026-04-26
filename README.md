# Sistema de calificaciones de evidencias

Proyecto web sencillo para la evidencia `GA7-220501096-AA3-EV01`.
Fue creado con Spring Initializr, Spring Boot, Spring MVC, Thymeleaf, Spring Data JPA, Hibernate y H2.

## Objetivo

Registrar calificaciones de evidencias entregadas por aprendices. El modulo relaciona:

- Fichas de formacion.
- Aprendices.
- Instructores.
- Evidencias.
- Calificaciones.

## Frontend

El frontend esta construido con Thymeleaf, HTML y CSS propio:

- `/login`: inicio de sesion con Spring Security.
- `/calificaciones`: dashboard con promedio, totales y tabla de registros.
- `/calificaciones/nueva`: formulario validado para registrar una calificacion.
- `src/main/resources/static/css/app.css`: estilos responsive del modulo.

## Hibernate en el proyecto

Hibernate se usa como proveedor JPA mediante `spring-boot-starter-data-jpa`.
Las clases del paquete `domain` son entidades persistentes y se mapean a tablas con anotaciones como:

- `@Entity`
- `@Table`
- `@Id`
- `@GeneratedValue`
- `@ManyToOne`
- `@Column`

El repositorio `CalificacionRepository` usa `@EntityGraph` para cargar aprendiz, ficha, instructor y evidencia en una consulta controlada, evitando consultas repetidas al listar calificaciones.

## Requisitos

- Java 21 LTS
- Maven 3.9 o superior
- Git

## Ejecutar

```powershell
.\mvnw.cmd spring-boot:run
```

Abrir:

- Aplicacion: http://localhost:8080
- Login: usuario `instructor`, clave `Sena2026*`
- Consola H2: http://localhost:8080/h2-console

Opcionalmente puede cambiar el usuario demo antes de ejecutar:

```powershell
$env:APP_LOGIN_USER='instructor'
$env:APP_LOGIN_PASSWORD='OtraClaveSegura*'
```

Datos H2:

- JDBC URL: `jdbc:h2:mem:calificacionesdb`
- Usuario: `sa`
- Password: vacio

## Pruebas

```powershell
.\mvnw.cmd test
```

## Estructura principal

```text
src/main/java/co/edu/sena/calificaciones
  controller   Controladores MVC
  domain       Entidades JPA/Hibernate
  dto          Formularios validados
  repository   Repositorios Spring Data JPA
  service      Logica transaccional
src/main/resources/templates
  calificaciones/lista.html
  calificaciones/formulario.html
src/main/resources/static
  css/app.css
```

## Versionamiento

El proyecto esta inicializado con Git. Para publicar:

```powershell
git remote add origin https://github.com/USUARIO/calificaciones-evidencias.git
git push -u origin main
```

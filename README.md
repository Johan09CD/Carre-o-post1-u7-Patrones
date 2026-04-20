# Sistema de Gestión de Tareas — API REST

**Unidad 7 — Patrones Arquitectónicos I**
**Materia:** Patrones de Diseño de Software
**Estudiante:** Johan Carreño
**Universidad de Santander — UDES | Ingeniería de Sistemas 2026**
**Repositorio:** https://github.com/Johan09CD/Carre-o-post1-u7-Patrones.git

---

## Descripción del Proyecto

Este proyecto implementa una API REST completa para gestión de tareas aplicando arquitectura en capas estricta con Spring Boot 3. El sistema organiza el código en cuatro capas bien definidas: Presentación, Aplicación, Dominio e Infraestructura, cada una con responsabilidades claramente delimitadas y sin dependencias cruzadas entre ellas.

---

## Arquitectura en Capas

La arquitectura implementada sigue el patrón de capas estricto donde cada capa solo se comunica con la capa inmediatamente inferior. La capa de Presentación recibe las peticiones HTTP y delega al Servicio. La capa de Aplicación contiene la lógica de negocio y orquesta el Repositorio. La capa de Dominio define las entidades y excepciones de negocio. La capa de Infraestructura gestiona la persistencia con JPA y H2.

El flujo de dependencias es el siguiente: el Cliente HTTP se comunica con la capa de Presentación que contiene TareaController y GlobalExceptionHandler. La Presentación delega a la capa de Aplicación que contiene TareaService. La Aplicación se comunica con la capa de Infraestructura que contiene TareaRepository. Tanto la Aplicación como la Infraestructura dependen de la capa de Dominio que contiene Tarea, EstadoTarea y TareaNotFoundException.

---

## Estructura del Proyecto

El proyecto tareas tiene la siguiente estructura dentro de src/main/java/com/example/tareas: la carpeta controller contiene TareaController.java y GlobalExceptionHandler.java de la capa de presentación. La carpeta service contiene TareaService.java de la capa de aplicación. La carpeta domain contiene las subcarpetas model con Tarea.java y EstadoTarea.java, y exception con TareaNotFoundException.java y TituloInvalidoException.java. La carpeta repository contiene TareaRepository.java de la capa de infraestructura. En la raíz del paquete se encuentra TareasApplication.java como clase principal de Spring Boot.

---

## Endpoints Disponibles

La API expone los siguientes endpoints bajo la ruta base /api/tareas. El endpoint GET /api/tareas retorna la lista completa de tareas con código 200 OK. El endpoint GET /api/tareas/{id} retorna una tarea específica por su ID con código 200 OK, o 404 Not Found si no existe. El endpoint POST /api/tareas crea una nueva tarea recibiendo el JSON en el cuerpo de la petición y retorna 201 Created, o 400 Bad Request si el título está vacío. El endpoint PATCH /api/tareas/{id}/estado actualiza el estado de una tarea enviando el nuevo estado como parámetro de consulta y retorna 200 OK. El endpoint DELETE /api/tareas/{id} elimina una tarea y retorna 204 No Content.

---

## Cómo ejecutar el proyecto

Para ejecutar el proyecto se requiere Java JDK 17 o superior y Maven 3.8 o superior. Desde la raíz del proyecto se ejecuta el comando mvn spring-boot:run para iniciar la aplicación. La API queda disponible en http://localhost:8080/api/tareas y la consola H2 en http://localhost:8080/h2-console con la URL de conexión jdbc:h2:mem:tareasdb, usuario sa y contraseña vacía.

---

## Evidencia de Ejecución

### Aplicación iniciada correctamente

Consola de IntelliJ mostrando que Spring Boot arrancó sin errores en el puerto 8080.

![01-app-iniciada](img/01-app-iniciada.png)

---

### POST exitoso — Crear tarea (201 Created)

Petición POST a /api/tareas con JSON válido retorna la tarea creada con su ID asignado.

![02-post-crear-tarea](img/02-post-crear-tarea.png)

---

### POST sin título — Error de validación (400 Bad Request)

Petición POST sin el campo titulo retorna el mensaje de validación definido en la entidad.

![03-validacion-400](img/03-validacion-400.png)

---

### GET por ID inexistente — Not Found (404)

Petición GET a /api/tareas/999 retorna el mensaje de error definido en TareaNotFoundException.

![04-not-found-404](img/04-not-found-404.png)

---

### PATCH cambiar estado (200 OK)

Petición PATCH a /api/tareas/1/estado?estado=EN_PROGRESO actualiza el estado correctamente.

![05-patch-estado](img/05-patch-estado.png)

---

### Delete eliminar

![06-Delete-eliminar](img/06-delete-eliminar.png)
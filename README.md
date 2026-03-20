# API BIBLIOTECA

Este proyecto consiste en el desarrollo de una aplicación web para la gestión de una biblioteca escolar. Está compuesta por un backend desarrollado como API REST y un frontend en React que consume dichos servicios. El sistema permite administrar libros, lectores, préstamos y autenticación de bibliotecarios, implementando operaciones CRUD y control básico de acceso.

El desarrollo utiliza las siguientes tecnologías: en el backend se emplea Spring Boot 3.x, Java 17, Spring Data JPA, Maven y MySQL; en el frontend se utiliza React, Axios, React Router y Bootstrap/CSS para la interfaz de usuario.

Para ejecutar el proyecto se requiere contar con Java 17 o superior, Node.js y npm, Maven, un servidor MySQL activo, un navegador web y opcionalmente Postman para realizar pruebas a la API.

Para instalar las dependencias, primero se debe acceder a la carpeta del backend y ejecutar el comando:

mvn clean install

Posteriormente, en la carpeta del frontend se deben instalar las dependencias con:

npm install

Para ejecutar la aplicación, en el backend se utiliza el comando:

mvn spring-boot:run

La API estará disponible en la dirección http://localhost:9090. Para el frontend, se ejecuta:

npm start

y la aplicación estará disponible en http://localhost:3000.

La API expone diversos endpoints para la gestión del sistema. En el módulo de libros, se puede obtener el listado completo mediante GET /libros, lo cual retorna un arreglo de objetos con atributos como isbn, titulo, autor, editorial, stock y disponible. También es posible obtener un libro específico mediante GET /libros/{isbn}; si el libro existe se devuelve el objeto correspondiente, en caso contrario se retorna un mensaje de error indicando que el libro no fue encontrado. Para registrar un libro se utiliza POST /libros enviando un JSON como: { "isbn": "12345", "titulo": "Java Básico", "autor": "Juan Pérez", "editorial": "Pearson", "stock": 10, "disponible": true }, y el sistema responde con el mismo objeto almacenado. Asimismo, se puede actualizar un libro con PUT /libros/{isbn} y eliminarlo con DELETE /libros/{isbn}.

En el módulo de lectores, se pueden consultar todos los registros con GET /lectores. Para crear un lector se utiliza POST /lectores enviando un JSON como: { "nombre": "Juan Pérez", "correo": "juan@gmail.com", "telefono": "4411234567", "direccion": "Av. Universidad 123", "profesor": false }, obteniendo como respuesta el objeto con su identificador asignado. También es posible eliminar un lector mediante DELETE /lectores/{id}.

En el módulo de préstamos, se puede consultar la información mediante GET /prestamos y registrar nuevos préstamos utilizando POST /prestamos.

El sistema también incluye un mecanismo de autenticación básica para bibliotecarios. El login se realiza mediante el endpoint POST /api/bibliotecarios/login enviando un JSON como: { "correo": "lucia@biblio.com", "telefono": "4411234567" }. Si las credenciales son correctas, el sistema devuelve un objeto con los datos del bibliotecario; en caso contrario, responde con un código 401 y el mensaje "Credenciales incorrectas".

Para validar el funcionamiento del sistema se realizaron pruebas utilizando Postman, verificando operaciones como la consulta de libros, la creación de lectores, el inicio de sesión con credenciales válidas e inválidas y la correcta respuesta del sistema ante errores como recursos no encontrados (404) o acceso no autorizado (401). Las evidencias de estas pruebas pueden incluir capturas de pantalla, una colección exportada de Postman o enlaces a almacenamiento externo como Google Drive.

El sistema sigue una arquitectura basada en capas (Controller, Service, Repository), utiliza ResponseEntity para el manejo adecuado de respuestas HTTP, implementa validaciones básicas de autenticación y logra una integración completa entre el frontend y el backend.
# REST API con Spring Boot y MySQL
Este proyecto es una aplicación de ejemplo que implementa una API RESTful utilizando Spring Boot para la gestión de notas. La aplicación realiza operaciones CRUD (Crear, Leer, Actualizar, Borrar) y se conecta a una base de datos MySQL para la persistencia de los datos. El proyecto es ideal para quienes buscan entender cómo construir una API REST completa en Java.

## 🚀 Tecnologías utilizadas
Java ☕

Spring Boot: Para el desarrollo de la API REST.

Maven: Para la gestión de dependencias del proyecto.

MySQL: Como sistema de gestión de base de datos.

Spring Data JPA: Para la capa de persistencia y el mapeo de objetos a la base de datos.

## 🛠️ Requisitos previos
Asegúrate de tener instalados los siguientes componentes en tu sistema:

* Java 1.8 o superior.

* Maven 3.x.

* MySQL 5.x o superior.

## ⚙️ Instrucciones de configuración y ejecución
### Clonar el repositorio

```bash
git clone https://github.com/AntonioDV-web/REST-API-Java-Spring-MySQL-Intecap.git
```
### Crear la base de datos MySQL
Abre tu cliente de MySQL y ejecuta el siguiente comando para crear la base de datos que usará la aplicación:
```bash
CREATE DATABASE notes_app;
```
### Configurar las credenciales de la base de datos
Abre el archivo src/main/resources/application.properties y actualiza el nombre de usuario y la contraseña según tu instalación de MySQL.

```bash
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_CONTRASEÑA
```
### Compilar y ejecutar la aplicación
Desde la raíz del proyecto, utiliza Maven para empaquetar y ejecutar la aplicación:

```bash
mvn package
java -jar target/easy-notes-1.0.0.jar
```

Alternativamente, puedes ejecutar la aplicación sin empaquetarla:

````
mvn spring-boot:run
````

## 💡 Endpoints de la API
La API expone los siguientes puntos de acceso para la gestión de notas, los cuales puedes probar con herramientas como Postman o Insomnia:

* GET /api/notes: Obtiene todas las notas.

* POST /api/notes: Crea una nueva nota.

* GET /api/notes/{noteId}: Obtiene una nota por su ID.

* PUT /api/notes/{noteId}: Actualiza una nota existente.

* DELETE /api/notes/{noteId}: Elimina una nota por su ID.

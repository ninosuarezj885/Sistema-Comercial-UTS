
# Sistema Comercial UTS

## 1. Descripción del proyecto

Sistema Comercial UTS es una aplicación web desarrollada como proyecto académico para la gestión de procesos comerciales.

La aplicación permite administrar información de clientes, proveedores y productos, así como registrar y consultar ventas y sus respectivos detalles. También cuenta con un sistema de inicio de sesión para controlar el acceso de los usuarios.

## 2. Objetivo general

Desarrollar una aplicación web que facilite la gestión de la información comercial mediante una plataforma organizada, utilizando tecnologías de desarrollo web, una base de datos relacional y herramientas de seguridad para proteger el acceso al sistema.

## 3. Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Security
- Thymeleaf
- HTML5
- CSS3
- Bootstrap
- MySQL
- Maven
- NetBeans

## 4. Funcionalidades del sistema

- Inicio de sesión.
- Página principal del sistema.
- Gestión de clientes.
- Gestión de proveedores.
- Gestión de productos.
- Registro y consulta de ventas.
- Consulta de detalles de ventas.
- Gestión de usuarios.
- Control de acceso según el rol del usuario.
- Cierre de sesión.

## 5. Seguridad y autenticación

El sistema cuenta con un módulo de inicio de sesión desarrollado utilizando Spring Security y Thymeleaf.

Entre sus características principales se encuentran:

- Autenticación de usuarios mediante nombre de usuario y contraseña.
- Protección de las rutas del sistema.
- Asignación de permisos según el rol del usuario.
- Manejo de dos roles: Administrador y Vendedor.
- Restricción de acceso a determinadas funcionalidades según los permisos asignados.
- Cierre de sesión seguro.

### Roles del sistema

**Administrador:**
- Tiene acceso a las funcionalidades administrativas del sistema.
- Puede gestionar usuarios.
- Puede administrar proveedores.
- Cuenta con permisos para realizar operaciones administrativas.

**Vendedor:**
- Puede acceder a las funcionalidades comerciales autorizadas.
- Puede consultar y gestionar las operaciones permitidas según sus permisos.
- No tiene acceso a las funcionalidades exclusivas del administrador.

## 6. Base de datos

Nombre de la base de datos: `proyectocorte3`

La base de datos contiene las siguientes tablas principales:

- cliente
- productos
- proveedor
- usuario
- venta
- detalleventa

El script SQL para crear las tablas e insertar los registros de ejemplo se encuentra en la carpeta `Documentacion`.

## 7. Instalación y ejecución

### Requisitos

- Java JDK 17.
- MySQL o MariaDB.
- NetBeans.
- Maven.

### Configuración de la base de datos

1. Abrir phpMyAdmin.
2. Crear una base de datos llamada `proyectocorte3`.
3. Importar el archivo `BaseParcial1.sql`, ubicado en la carpeta `Documentacion`.
4. Verificar la conexión a la base de datos en el archivo `application.properties`.
5. Comprobar que el usuario y la contraseña de MySQL estén configurados correctamente.

### Ejecutar el proyecto

1. Abrir el proyecto en NetBeans.
2. Verificar la configuración de la conexión a MySQL.
3. Ejecutar la clase principal `DemoApplication`.
4. Esperar a que Spring Boot inicie correctamente.
5. Abrir el navegador y entrar a:

   `http://localhost:8080`

6. Iniciar sesión con un usuario registrado en la base de datos.

## 8. Estructura del proyecto

- `src/main/java`: contiene las clases Java del sistema, organizadas en controladores, modelos, repositorios, servicios y configuración de seguridad.
- `src/main/resources/templates`: contiene las páginas HTML desarrolladas con Thymeleaf.
- `src/main/resources/static`: contiene archivos CSS, imágenes y otros recursos estáticos.
- `pom.xml`: contiene las dependencias y configuración de Maven.
- `mvnw` y `mvnw.cmd`: permiten ejecutar Maven mediante el wrapper incluido en el proyecto.
- `Documentacion`: contiene los documentos del proyecto, el diagrama entidad-relación y el script SQL.

## 9. Documentación

En la carpeta `Documentacion` se encuentran los siguientes archivos:

- Documento guía del proyecto en PDF.
- Diagrama entidad-relación (DER).
- Script SQL de la base de datos.

## 10. Autores

- Juan David Niño Suárez
- Omar Elías Picón Pérez

## 11. Institución

Unidades Tecnológicas de Santander (UTS).

Proyecto académico – Programación Java.

## 12. Video de sustentación

En el siguiente enlace se encuentra el video de sustentación del proyecto:

https://youtu.be/ZoLmRz_-13E?si=iPmlzuLcRXFFiU6n 

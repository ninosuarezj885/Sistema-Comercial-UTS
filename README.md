
# Sistema Comercial UTS

## 1. Descripción del proyecto

Sistema Comercial UTS es una aplicación web desarrollada como proyecto académico para la gestión de procesos comerciales.

La aplicación permite administrar información de clientes, proveedores y productos, así como registrar y consultar ventas y sus respectivos detalles.

## 2. Objetivo general

Desarrollar una aplicación web que facilite la gestión de la información comercial mediante una plataforma organizada, utilizando tecnologías de desarrollo web y una base de datos relacional.

## 3. Tecnologías utilizadas

- Java 17
- Spring Boot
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

## 5. Base de datos

Nombre de la base de datos: `proyectocorte3`

La base de datos contiene las siguientes tablas principales:

- cliente
- productos
- proveedor
- usuario
- venta
- detalleventa

El script SQL para crear las tablas e insertar los registros de ejemplo se encuentra en la carpeta `Documentacion`.

## 6. Instalación y ejecución

### Requisitos

- Java JDK 17.
- MySQL o MariaDB.
- NetBeans.
- Maven.

### Configuración de la base de datos

1. Abrir phpMyAdmin.
2. Crear una base de datos llamada `proyectocorte3`.
3. Importar el archivo `BaseParcial1.sql`, ubicado en la carpeta `Documentacion`.
4. Verificar la conexión a la base de datos en `application.properties`.

### Ejecutar el proyecto

1. Abrir el proyecto en NetBeans.
2. Verificar la configuración de la conexión a MySQL.
3. Ejecutar la clase principal `DemoApplication`.
4. Abrir el navegador y entrar a:

   `http://localhost:8080`

## 7. Estructura del proyecto

- `src/main/java`: contiene las clases Java del sistema.
- `src/main/resources/templates`: contiene las páginas HTML desarrolladas con Thymeleaf.
- `src/main/resources/static`: contiene archivos CSS, imágenes y recursos estáticos.
- `pom.xml`: contiene las dependencias y configuración de Maven.
- `Documentacion`: contiene el documento del proyecto, el diagrama entidad-relación y el script SQL.

## 8. Documentación

En la carpeta `Documentacion` se encuentran:

- Documento guía del proyecto en PDF.
- Diagrama entidad-relación (DER).
- Script SQL de la base de datos.

## 9. Autores

- Juan David Niño Suárez
- Omar Elías Picón Pérez

## 10. Institución

Unidades Tecnológicas de Santander (UTS).

Proyecto académico – Programación Java.

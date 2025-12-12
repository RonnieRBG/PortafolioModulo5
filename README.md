=============================================================================
PROYECTO: SISTEMA DE GESTIÓN DE BIBLIOTECA (JAVA EE)
=============================================================================

DESCRIPCIÓN:
Aplicación web dinámica basada en el patrón MVC (Modelo-Vista-Controlador) 
para gestionar el catálogo de libros y solicitudes de préstamos de una 
biblioteca universitaria.

TECNOLOGÍAS:
- Java EE (Servlets, JSP)
- JDBC (Conexión a Datos)
- Apache Tomcat 11 (Servidor de Aplicaciones)
- MySQL 8 (Base de Datos)
- HTML5/CSS3 (Interfaz)

=============================================================================
INSTRUCCIONES DE DESPLIEGUE
=============================================================================

PASO 1: CONFIGURACIÓN DE LA BASE DE DATOS
-----------------------------------------
1. Asegúrese de tener MySQL corriendo.
2. Abra su cliente SQL (MySQL Workbench o consola) y ejecute el siguiente script
   para crear la base de datos y las tablas necesarias:

   CREATE DATABASE biblioteca_db;
   USE biblioteca_db;

   CREATE TABLE libros (
       id INT AUTO_INCREMENT PRIMARY KEY,
       titulo VARCHAR(100) NOT NULL,
       autor VARCHAR(100) NOT NULL,
       disponible TINYINT(1) DEFAULT 1
   );

   CREATE TABLE solicitudes (
       id INT AUTO_INCREMENT PRIMARY KEY,
       nombre_usuario VARCHAR(100) NOT NULL,
       correo VARCHAR(100) NOT NULL,
       id_libro INT,
       fecha_solicitud DATE,
       FOREIGN KEY (id_libro) REFERENCES libros(id)
   );

   INSERT INTO libros (titulo, autor, disponible) VALUES 
   ('Cien años de soledad', 'Gabriel García Márquez', 1),
   ('El Principito', 'Antoine de Saint-Exupéry', 1),
   ('Don Quijote', 'Miguel de Cervantes', 1);

3. Verifique que las credenciales en el archivo 'src/com/biblioteca/util/ConexionDB.java'
   coincidan con su instalación local (usuario y contraseña).

PASO 2: COMPILACIÓN Y EMPAQUETADO (.WAR)
----------------------------------------
Si desea compilar el proyecto desde el código fuente en Eclipse:

1. Importe el proyecto en Eclipse IDE for Enterprise Java Developers.
2. Asegúrese de que la librería 'mysql-connector-j.jar' esté en 'WebContent/WEB-INF/lib'.
3. Haga clic derecho sobre el proyecto > Export > WAR file.
4. Seleccione el destino (ej. Escritorio) y nombre el archivo como "BibliotecaApp.war".
5. Marque la casilla "Export source files" si se requiere.
6. Haga clic en Finish.

PASO 3: DESPLIEGUE EN TOMCAT
----------------------------
1. Localice el directorio de instalación de Apache Tomcat.
2. Copie el archivo "BibliotecaApp.war" generado en el paso anterior.
3. Pegue el archivo dentro de la carpeta "webapps" de Tomcat.
   (Ruta ej: C:\apache-tomcat-11.0.4\webapps\)
4. Inicie el servidor ejecutando "startup.bat" (Windows) o "startup.sh" (Linux/Mac)
   desde la carpeta "bin".

PASO 4: ACCESO
--------------
Una vez iniciado el servidor, abra su navegador web e ingrese a:

http://localhost:8080/BibliotecaApp/Catalogo

- Para ver la administración: http://localhost:8080/BibliotecaApp/Admin
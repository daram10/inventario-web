# Inventario Supermercado - Java Servlets y JSP

Aplicación web en Java que gestiona el inventario de un supermercado de pequeña superficie usando Servlets y JSP con métodos GET y POST, conectada a una base de datos MySQL.

## Autora
Danna Ramirez
Programa: Análisis y Desarrollo de Software - SENA
Evidencia: GA7-220501096-AA2-EV02

## Tecnologías
- Java 17
- Servlets y JSP
- MySQL 8.0
- Apache Tomcat 9

## Estructura del proyecto
- `src/java/inventario/modelo/` → clase Producto
- `src/java/inventario/conexion/` → conexión a MySQL
- `src/java/inventario/operaciones/` → operaciones CRUD
- `src/java/inventario/servlet/` → servlet principal (GET y POST)
- `web/index.jsp` → lista de productos y formulario agregar
- `web/editar.jsp` → formulario actualizar producto
- `web/css/` → estilos de la aplicación
- `web/WEB-INF/web.xml` → configuración del servidor
- `sql/` → script de base de datos

## Cómo ejecutar
1. Ejecutar `sql/inventario.sql` en MySQL Workbench
2. Cambiar la contraseña en `Conexion.java`
3. Abrir el proyecto en NetBeans con Apache Tomcat configurado
4. Ejecutar el proyecto
5. Abrir en el navegador: `http://localhost:8080/inventario-web/productos`

## Funcionalidades
- Ver lista de productos (método GET)
- Agregar producto desde formulario (método POST)
- Editar producto existente (GET + POST)
- Eliminar producto con confirmación (GET)

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="inventario.modelo.Producto" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Editar Producto</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<h1>Editar Producto</h1>

<%
    Producto p = (Producto) request.getAttribute("producto");
%>

<div class="seccion">
    <!-- Formulario de edición (POST con accion=actualizar) -->
    <form action="productos" method="POST">
        <input type="hidden" name="accion" value="actualizar">
        <input type="hidden" name="id"     value="<%= p.getId() %>">

        <label>Nombre:</label>
        <input type="text" name="nombre" value="<%= p.getNombre() %>" required maxlength="100"><br>

        <label>Categoría:</label>
        <input type="text" name="categoria" value="<%= p.getCategoria() %>" required maxlength="50"><br>

        <label>Precio:</label>
        <input type="number" name="precio" step="0.01" min="0"
               value="<%= p.getPrecio() %>" required><br>

        <label>Cantidad:</label>
        <input type="number" name="cantidad" min="0"
               value="<%= p.getCantidad() %>" required><br>

        <button type="submit">Actualizar producto</button>
        <a href="productos">Cancelar</a>
    </form>
</div>

</body>
</html>

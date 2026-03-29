<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="inventario.modelo.Producto" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Inventario - Supermercado</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<h1>Inventario del Supermercado</h1>

<!-- ── FORMULARIO: AGREGAR PRODUCTO (POST) ─────────────────────── -->
<div class="seccion">
    <h2>Agregar nuevo producto</h2>
    <form action="productos" method="POST">
        <input type="hidden" name="accion" value="insertar">

        <label>Nombre:</label>
        <input type="text" name="nombre" required maxlength="100"><br>

        <label>Categoría:</label>
        <input type="text" name="categoria" required maxlength="50"><br>

        <label>Precio:</label>
        <input type="number" name="precio" step="0.01" min="0" required><br>

        <label>Cantidad:</label>
        <input type="number" name="cantidad" min="0" required><br>

        <button type="submit">Guardar producto</button>
    </form>
</div>

<!-- ── TABLA: LISTAR PRODUCTOS (GET) ──────────────────────────── -->
<div class="seccion">
    <h2>Productos en inventario</h2>

    <%
        List<Producto> lista = (List<Producto>) request.getAttribute("lista");
        if (lista == null || lista.isEmpty()) {
    %>
        <p>No hay productos registrados.</p>
    <%
        } else {
    %>
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Categoría</th>
                <th>Precio</th>
                <th>Cantidad</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
        <%
            for (Producto p : lista) {
        %>
            <tr>
                <td><%= p.getId() %></td>
                <td><%= p.getNombre() %></td>
                <td><%= p.getCategoria() %></td>
                <td>$<%= String.format("%.2f", p.getPrecio()) %></td>
                <td><%= p.getCantidad() %></td>
                <td>
                    <!-- Botón Editar: GET con accion=editar -->
                    <a href="productos?accion=editar&id=<%= p.getId() %>">Editar</a>
                    &nbsp;|&nbsp;
                    <!-- Botón Eliminar: GET con accion=eliminar -->
                    <a href="productos?accion=eliminar&id=<%= p.getId() %>"
                       onclick="return confirm('¿Seguro que desea eliminar este producto?')">
                        Eliminar
                    </a>
                </td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
    <%
        }
    %>
</div>

</body>
</html>

package inventario.servlet;

import inventario.dao.ProductoDAO;
import inventario.modelo.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * Servlet principal que maneja todas las operaciones CRUD del inventario.
 * URL: http://localhost:8080/inventario-web/productos
 *
 * Método GET  → listar productos / mostrar formulario de edición
 * Método POST → insertar / actualizar / eliminar producto
 *
 * Autora: Danna Ramirez
 */
@WebServlet("/productos")
public class ProductoServlet extends HttpServlet {

    private ProductoDAO dao = new ProductoDAO();

    // ─────────────────────────────────────────────────────────
    // GET: listar productos o cargar formulario de edición
    // ─────────────────────────────────────────────────────────
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if ("editar".equals(accion)) {
            // Cargar producto para editar
            int id = Integer.parseInt(request.getParameter("id"));
            Producto producto = dao.buscarPorId(id);
            request.setAttribute("producto", producto);
            request.getRequestDispatcher("/editar.jsp").forward(request, response);

        } else if ("eliminar".equals(accion)) {
            // Eliminar producto y volver a la lista
            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminarProducto(id);
            response.sendRedirect("productos");

        } else {
            // Listar todos los productos (acción por defecto)
            List<Producto> lista = dao.listarProductos();
            request.setAttribute("lista", lista);
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }

    // ─────────────────────────────────────────────────────────
    // POST: insertar o actualizar un producto
    // ─────────────────────────────────────────────────────────
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Configurar encoding para caracteres especiales
        request.setCharacterEncoding("UTF-8");

        String accion = request.getParameter("accion");

        if ("insertar".equals(accion)) {
            // Leer datos del formulario
            String nombre    = request.getParameter("nombre");
            String categoria = request.getParameter("categoria");
            double precio    = Double.parseDouble(request.getParameter("precio"));
            int    cantidad  = Integer.parseInt(request.getParameter("cantidad"));

            Producto nuevo = new Producto(nombre, categoria, precio, cantidad);
            dao.insertarProducto(nuevo);

        } else if ("actualizar".equals(accion)) {
            int    id       = Integer.parseInt(request.getParameter("id"));
            String nombre    = request.getParameter("nombre");
            String categoria = request.getParameter("categoria");
            double precio    = Double.parseDouble(request.getParameter("precio"));
            int    cantidad  = Integer.parseInt(request.getParameter("cantidad"));

            Producto actualizado = new Producto(id, nombre, categoria, precio, cantidad);
            dao.actualizarProducto(actualizado);
        }

        // Volver siempre a la lista después de insertar o actualizar
        response.sendRedirect("productos");
    }
}

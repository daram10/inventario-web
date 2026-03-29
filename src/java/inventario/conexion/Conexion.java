package inventario.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase que gestiona la conexión a MySQL mediante JDBC.
 * Autora: Danna Ramirez
 */
public class Conexion {

    private static final String URL     = "jdbc:mysql://localhost:3306/inventario_supermercado";
    private static final String USUARIO = "root";
    private static final String CLAVE   = "root"; // <-- cambia por tu contraseña MySQL

    public static Connection obtenerConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }

    public static void cerrarConexion(Connection con) {
        if (con != null) {
            try { con.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}

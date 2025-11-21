package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * Clase de utilidad para la conexión a la base de datos.
 */
public class Conexion {

    // URL de conexión a la base de datos MySQL.
    private static String url = "jdbc:mysql://localhost:3306/SistemaUsuarios?useSSL=false&serverTimezone=UTC";
    // Nombre de usuario para la conexión a la base de datos.
    private static String username = "root";
    // Contraseña para la conexión a la base de datos.
    private static String password = "";

    /*
     * Bloque estático para registrar el driver de MySQL al cargar la clase.
     * Esto asegura que el driver esté disponible antes de intentar una conexión.
     */
    static {
        try {
            // Carga la clase del driver de MySQL.
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // Imprime la traza del error si no se encuentra la clase del driver.
            e.printStackTrace();
            // Lanza una excepción en tiempo de ejecución para detener la aplicación si el driver no se carga.
            throw new RuntimeException("Error al cargar el driver de MySQL", e);
        }
    }

    /*
     * Establece una conexión con la base de datos.
     *
     * @return un objeto Connection a la base de datos.
     * @throws SQLException si ocurre un error de acceso a la base de datos.
     */
    public static Connection getConnection() throws SQLException {
        // Utiliza DriverManager para obtener una conexión a la base de datos con la URL, usuario y contraseña especificados.
        return DriverManager.getConnection(url, username, password);
    }
}

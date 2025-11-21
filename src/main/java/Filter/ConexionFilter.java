// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024

package Filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletResponse;
import util.Conexion;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

/*
 * Filtro que intercepta todas las peticiones para gestionar la conexión a la base de datos.
 * Se asegura de que cada petición tenga una conexión activa y maneja las transacciones.
 */
@WebFilter("/*")
public class ConexionFilter implements Filter {

    /*
     * Se ejecuta para cada petición que coincida con el patrón del filtro.
     *
     * @param request      Objeto ServletRequest con la información de la petición
     * @param response     Objeto ServletResponse con la respuesta del servlet
     * @param filterChain  Cadena de filtros que continúa el procesamiento
     */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain)
            throws IOException, ServletException {

        // Obtener conexión desde util.Conexion usando try-with-resources
        try (Connection conn = Conexion.getConnection()) {

            // Deshabilitar auto-commit para manejar transacciones manualmente
            if (conn.getAutoCommit()) {
                conn.setAutoCommit(false);
            }

            try {
                // Hacer disponible la conexión para los servlets
                request.setAttribute("conn", conn);

                // Continuar con el siguiente filtro o servlet
                filterChain.doFilter(request, response);

                // Confirmar transacción
                conn.commit();

            } catch (SQLException e) {
                // Revertir cambios si ocurre error SQL
                conn.rollback();

                // Enviar error 500 al usuario
                ((HttpServletResponse) response)
                        .sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());

                // Lanzar excepción para que el contenedor registre el error
                throw new ServletException(e);
            }

        } catch (SQLException e) {
            // No se pudo obtener conexión → error grave
            throw new RuntimeException(e);
        }
    }
}

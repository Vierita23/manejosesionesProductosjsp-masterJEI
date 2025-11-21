package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import models.Producto;
import repositorio.ProductoRepositoryJdbcImplement;
import service.LoginService;
import service.LoginServiceSessionImpl;
import service.ProductoService;
import service.ProductoServiceJdbcImpl;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@WebServlet({"/productos.html", "/productos"})
public class ProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 1. Traemos la conexión (establecida por ConexionFilter)
        Connection conn = (Connection) req.getAttribute("conn");

        // 2. Instanciamos el objeto Producto ServiceJdbcImplement, usando la conexión
        ProductoService service = new ProductoServiceJdbcImpl(conn);
        List<Producto> productos = service.listar();

        // 3. Verificación de sesión para el login
        LoginService auth = new LoginServiceSessionImpl();
        Optional<String> usernameOptional = auth.getUsername(req);

        // 4. Establecer atributos para la vista
        req.setAttribute("productos", productos);
        req.setAttribute("username", usernameOptional); // Pasar el username optional al JSP

        // 5. Redirigir a JSP
        getServletContext().getRequestDispatcher("/producto.jsp").forward(req, resp);
    }
}

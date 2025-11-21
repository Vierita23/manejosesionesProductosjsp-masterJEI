package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import models.ItemCarro;
import models.Producto;
import repositorio.ProductoRepositoryJdbcImplement;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/agregar-carro")
public class AgregarCarroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Long id = Long.parseLong(req.getParameter("id"));

        ProductoRepositoryJdbcImplement repo = new ProductoRepositoryJdbcImplement();

        Producto producto;
        try {
            producto = repo.porId(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        HttpSession session = req.getSession();
        List<ItemCarro> carro = (List<ItemCarro>) session.getAttribute("carro");

        if (carro == null) {
            carro = new ArrayList<>();
            session.setAttribute("carro", carro);
        }

        ItemCarro item = new ItemCarro(producto);

        if (carro.contains(item)) {
            int index = carro.indexOf(item);
            carro.get(index).aumentarCantidad();
        } else {
            carro.add(item);
        }

        resp.sendRedirect("carro.jsp");
    }
}

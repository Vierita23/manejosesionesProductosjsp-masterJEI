package repositorio;

import models.Categoria;
import models.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositoryJdbcImplement implements Repository<Producto> {

    private Connection conn;

    public ProductoRepositoryJdbcImplement(Connection conn) {
        this.conn = conn;
    }

    public ProductoRepositoryJdbcImplement() {}

    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> productos = new ArrayList<>();

        String sql = "SELECT p.*, c.id AS idCategoria, c.nombre AS nombreCategoria " +
                "FROM productos p " +
                "INNER JOIN categorias c ON p.categoria_id = c.id " +
                "ORDER BY p.id ASC";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                productos.add(getProducto(rs));
            }
        }
        return productos;
    }

    @Override
    public Producto porId(Long id) throws SQLException {
        Producto producto = null;

        String sql = "SELECT p.*, c.id AS idCategoria, c.nombre AS nombreCategoria " +
                "FROM productos p " +
                "INNER JOIN categorias c ON p.categoria_id = c.id " +
                "WHERE p.id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    producto = getProducto(rs);
                }
            }
        }
        return producto;
    }

    @Override
    public void guardar(Producto producto) throws SQLException {

        if (producto.getId() != null && producto.getId() > 0) {
            // UPDATE
            String sql = "UPDATE productos SET nombre=?, categoria_id=?, stock=?, precio=?, descripcion=?, " +
                    "fecha_elaboracion=?, fecha_caducidad=?, condicion=? WHERE id=?";

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, producto.getNombreProducto());
                stmt.setLong(2, producto.getCategoria().getId());
                stmt.setInt(3, producto.getStock());
                stmt.setDouble(4, producto.getPrecio());
                stmt.setString(5, producto.getDescripcion());
                stmt.setDate(6, producto.getFechaElaboracion() != null
                        ? Date.valueOf(producto.getFechaElaboracion()) : null);
                stmt.setDate(7, producto.getFechaCaducidad() != null
                        ? Date.valueOf(producto.getFechaCaducidad()) : null);
                stmt.setInt(8, producto.getCondicion());
                stmt.setLong(9, producto.getId());
                stmt.executeUpdate();
            }

        } else {
            // INSERT
            String sql = "INSERT INTO productos (nombre, categoria_id, stock, precio, descripcion, " +
                    "fecha_elaboracion, fecha_caducidad, condicion) VALUES (?,?,?,?,?,?,?,?)";

            try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, producto.getNombreProducto());
                stmt.setLong(2, producto.getCategoria().getId());
                stmt.setInt(3, producto.getStock());
                stmt.setDouble(4, producto.getPrecio());
                stmt.setString(5, producto.getDescripcion());
                stmt.setDate(6, producto.getFechaElaboracion() != null
                        ? Date.valueOf(producto.getFechaElaboracion()) : null);
                stmt.setDate(7, producto.getFechaCaducidad() != null
                        ? Date.valueOf(producto.getFechaCaducidad()) : null);
                stmt.setInt(8, producto.getCondicion());

                stmt.executeUpdate();

                // Obtener ID generado
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        producto.setId(rs.getLong(1));
                    }
                }
            }
        }
    }

    @Override
    public void eliminar(Long id) throws SQLException {
        try (PreparedStatement stmt =
                     conn.prepareStatement("DELETE FROM productos WHERE id=?")) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    private Producto getProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();

        p.setId(rs.getLong("id"));
        p.setNombreProducto(rs.getString("nombre"));
        p.setStock(rs.getInt("stock"));
        p.setPrecio(rs.getDouble("precio"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setCondicion(rs.getInt("condicion"));

        Date fechaElab = rs.getDate("fecha_elaboracion");
        if (fechaElab != null) p.setFechaElaboracion(fechaElab.toLocalDate());

        Date fechaCad = rs.getDate("fecha_caducidad");
        if (fechaCad != null) p.setFechaCaducidad(fechaCad.toLocalDate());

        Categoria c = new Categoria();
        c.setId(rs.getLong("idCategoria"));
        c.setNombre(rs.getString("nombreCategoria"));
        p.setCategoria(c);

        return p;
    }
}

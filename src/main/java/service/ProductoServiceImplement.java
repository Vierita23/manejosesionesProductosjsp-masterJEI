package service;

import models.Categoria;
import models.Producto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImplement implements ProductoService {

    private List<Producto> productos;
    private final List<Categoria> categorias;

    public ProductoServiceImplement() {
        // Inicializar categorías
        Categoria c1 = new Categoria(1L, 1, "Productos derivados de la leche", "Lácteos");
        Categoria c2 = new Categoria(2L, 1, "Carnes rojas y blancas", "Carnes");
        Categoria c3 = new Categoria(3L, 1, "Productos frescos de la huerta", "Frutas y Verduras");
        categorias = Arrays.asList(c1, c2, c3);

        // Inicializar productos
        Producto p1 = new Producto(1L, "Leche Entera", c1, 20, 1.50, "Leche de vaca pasteurizada", "LE001", LocalDate.now().plusDays(10), LocalDate.now().plusDays(20), 1);
        Producto p2 = new Producto(2L, "Queso Fresco", c1, 15, 3.00, "Queso bajo en grasa", "QF002", LocalDate.now().plusDays(5), LocalDate.now().plusDays(15), 1);
        Producto p3 = new Producto(3L, "Filete de Res", c2, 10, 8.50, "Corte de primera calidad", "FR003", LocalDate.now().plusDays(2), LocalDate.now().plusDays(7), 1);
        Producto p4 = new Producto(4L, "Manzanas", c3, 50, 0.50, "Manzana roja fresca", "MA004", LocalDate.now().plusDays(15), LocalDate.now().plusDays(30), 1);
        productos = new ArrayList<>(Arrays.asList(p1, p2, p3, p4));
    }

    @Override
    public List<Producto> listar() {
        return this.productos;
    }

    @Override
    public Optional<Producto> porId(Long id) {
        return productos.stream().filter(p -> p.getId().equals(id)).findAny();
    }

    @Override
    public void guardar(Producto producto) {
        if (producto.getId() != null && producto.getId() > 0) {
            // Actualizar producto existente
            productos.replaceAll(p -> p.getId().equals(producto.getId()) ? producto : p);
        } else {
            // Agregar nuevo producto
            Long newId = productos.stream().mapToLong(Producto::getId).max().orElse(0L) + 1;
            producto.setId(newId);
            productos.add(producto);
        }
    }

    @Override
    public void eliminar(Long id) {
        productos.removeIf(p -> p.getId().equals(id));
    }

    @Override
    public List<Categoria> listarCategoria() {
        return this.categorias;
    }

    @Override
    public Optional<Categoria> porIdCategoria(Long id) {
        return categorias.stream().filter(c -> c.getId().equals(id)).findAny();
    }
}

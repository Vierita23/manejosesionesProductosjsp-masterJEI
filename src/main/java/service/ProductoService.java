package service;

import models.Categoria;
import models.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> listar();
    Optional<Producto> porId(Long id);
    void guardar(Producto producto); // Agregado
    void eliminar(Long id); // Agregado

    // Métodos para Categoría (Agregados)
    List<Categoria> listarCategoria();
    Optional<Categoria> porIdCategoria(Long id);
}

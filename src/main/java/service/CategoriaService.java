package service;

import models.Categoria;

import java.util.List;

public interface CategoriaService {

    // Listar todas las categorías
    List<Categoria> listar();

    // Buscar una categoría por su ID
    Categoria buscarPorId(int id);

    // Guardar una categoría nueva
    void guardar(Categoria categoria);

    // Actualizar una categoría existente
    void actualizar(Categoria categoria);

    // Eliminar una categoría por su ID
    void eliminar(int id);
}

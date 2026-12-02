
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.CategoryDataContext;
import com.sakila.models.Category;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con las categorías de películas de Sakila.
 *
 * Se comunica con CategoryDataContext para gestionar
 * los registros de categorías.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class CategoryController {

    /** Contexto encargado del acceso a los datos de categorías. */
    private final CategoryDataContext contexto;

    /**
     * Construye el controlador e inicializa su contexto de datos.
     */
    public CategoryController() {
        contexto = new CategoryDataContext();
    }

    /**
     * Obtiene todas las categorías registradas.
     *
     * @return lista de categorías
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<Category> listarCategorias() throws SQLException {
        return contexto.get();
    }

    /**
     * Busca una categoría mediante su identificador.
     *
     * @param id identificador de la categoría
     * @return categoría encontrada o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Category buscarCategoria(int id) throws SQLException {
        return contexto.get(id);
    }

    /**
     * Registra una nueva categoría.
     *
     * @param categoria categoría que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrarCategoria(Category categoria) throws SQLException {
        contexto.post(categoria);
    }

    /**
     * Actualiza los datos de una categoría existente.
     *
     * @param categoria categoría con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizarCategoria(Category categoria) throws SQLException {
        contexto.put(categoria);
    }

    /**
     * Elimina una categoría mediante su identificador.
     *
     * @param id identificador de la categoría que se desea eliminar
     * @throws SQLException si la categoría no existe o ocurre
     * un error durante la eliminación
     */
    public void eliminarCategoria(int id) throws SQLException {
        Category categoria = contexto.get(id);

        if (categoria == null) {
            throw new SQLException("No se encontró la categoría.");
        }

        contexto.delete(id);
    }
}

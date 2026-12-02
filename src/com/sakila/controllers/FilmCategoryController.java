
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.FilmCategoryDataContext;
import com.sakila.models.FilmCategory;

/**
 * Controlador encargado de administrar las relaciones
 * entre películas y categorías en la base de datos Sakila.
 *
 * Utiliza FilmCategoryDataContext para registrar, consultar,
 * actualizar y eliminar las relaciones.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class FilmCategoryController {

    /** Contexto encargado del acceso a las relaciones entre películas y categorías. */
    private final FilmCategoryDataContext dataContext =
            new FilmCategoryDataContext();

    /**
     * Registra una nueva relación entre una película y una categoría.
     *
     * @param relacion relación que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrar(FilmCategory relacion) throws SQLException {
        dataContext.post(relacion);
    }

    /**
     * Busca una relación mediante el identificador de la categoría
     * y el identificador de la película.
     *
     * @param categoryId identificador de la categoría
     * @param filmId identificador de la película
     * @return relación encontrada o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public FilmCategory buscar(int categoryId, int filmId) throws SQLException {
        return dataContext.get(new Object[]{categoryId, filmId});
    }

    /**
     * Obtiene todas las relaciones entre películas y categorías.
     *
     * @return lista de relaciones registradas
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<FilmCategory> listar() throws SQLException {
        return dataContext.get();
    }

    /**
     * Actualiza una relación existente.
     *
     * @param relacion relación con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizar(FilmCategory relacion) throws SQLException {
        dataContext.put(relacion);
    }

    /**
     * Elimina una relación mediante los identificadores
     * de la categoría y de la película.
     *
     * @param categoryId identificador de la categoría
     * @param filmId identificador de la película
     * @throws SQLException si ocurre un error durante la eliminación
     */
    public void eliminar(int categoryId, int filmId) throws SQLException {
        dataContext.delete(new Object[]{categoryId, filmId});
    }
}

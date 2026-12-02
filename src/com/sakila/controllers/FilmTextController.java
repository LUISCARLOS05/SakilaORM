
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.FilmTextDataContext;
import com.sakila.models.FilmText;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con los textos de las películas de Sakila.
 *
 * Utiliza FilmTextDataContext para registrar, consultar,
 * actualizar y eliminar los textos asociados a las películas.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class FilmTextController {

    /** Contexto encargado del acceso a los textos de las películas. */
    private final FilmTextDataContext dataContext =
            new FilmTextDataContext();

    /**
     * Registra un nuevo texto de película.
     *
     * @param filmText texto de película que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrar(FilmText filmText) throws SQLException {
        dataContext.post(filmText);
    }

    /**
     * Busca el texto de una película mediante su identificador.
     *
     * @param filmId identificador de la película
     * @return texto encontrado o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public FilmText buscar(int filmId) throws SQLException {
        return dataContext.get(filmId);
    }

    /**
     * Obtiene todos los textos de películas registrados.
     *
     * @return lista de textos de películas
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<FilmText> listar() throws SQLException {
        return dataContext.get();
    }

    /**
     * Actualiza el texto de una película existente.
     *
     * @param filmText texto con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizar(FilmText filmText) throws SQLException {
        dataContext.put(filmText);
    }

    /**
     * Elimina el texto asociado a una película.
     *
     * @param filmId identificador de la película
     * @throws SQLException si ocurre un error durante la eliminación
     */
    public void eliminar(int filmId) throws SQLException {
        dataContext.delete(filmId);
    }
}

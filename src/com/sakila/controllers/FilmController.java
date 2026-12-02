
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.FilmDataContext;
import com.sakila.models.Film;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con las películas de la base de datos Sakila.
 *
 * Se comunica con FilmDataContext para registrar, consultar,
 * actualizar y eliminar películas.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class FilmController {

    /** Contexto encargado del acceso a los datos de películas. */
    private final FilmDataContext dataContext;

    /**
     * Construye el controlador e inicializa el contexto de datos.
     */
    public FilmController() {
        this.dataContext = new FilmDataContext();
    }

    /**
     * Registra una nueva película.
     *
     * @param film película que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrar(Film film) throws SQLException {
        dataContext.post(film);
    }

    /**
     * Busca una película mediante su identificador.
     *
     * @param id identificador de la película
     * @return película encontrada o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Film buscar(int id) throws SQLException {
        return dataContext.get(id);
    }

    /**
     * Obtiene todas las películas registradas.
     *
     * @return lista de películas
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<Film> listar() throws SQLException {
        return dataContext.get();
    }

    /**
     * Actualiza los datos de una película existente.
     *
     * @param film película con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizar(Film film) throws SQLException {
        dataContext.put(film);
    }

    /**
     * Elimina una película mediante su identificador.
     *
     * @param id identificador de la película que se desea eliminar
     * @throws SQLException si la película no existe o ocurre
     * un error durante la eliminación
     */
    public void eliminar(int id) throws SQLException {
        Film film = dataContext.get(id);

        if (film == null) {
            throw new SQLException("No se encontró la película.");
        }

        dataContext.delete(id);
    }

    /**
     * Registra una película utilizando el nombre alternativo del método.
     *
     * @param film película que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrarPelicula(Film film) throws SQLException {
        registrar(film);
    }

    /**
     * Busca una película mediante su identificador.
     *
     * @param id identificador de la película
     * @return película encontrada o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Film buscarPelicula(int id) throws SQLException {
        return buscar(id);
    }

    /**
     * Obtiene todas las películas registradas.
     *
     * @return lista de películas
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<Film> listarPeliculas() throws SQLException {
        return listar();
    }

    /**
     * Actualiza una película utilizando el nombre alternativo del método.
     *
     * @param film película con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizarPelicula(Film film) throws SQLException {
        actualizar(film);
    }

    /**
     * Elimina una película mediante su identificador.
     *
     * @param id identificador de la película que se desea eliminar
     * @throws SQLException si ocurre un error durante la eliminación
     */
    public void eliminarPelicula(int id) throws SQLException {
        eliminar(id);
    }
}

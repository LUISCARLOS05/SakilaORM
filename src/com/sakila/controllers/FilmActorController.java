
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.FilmActorDataContext;
import com.sakila.models.FilmActor;

/**
 * Controlador encargado de administrar las relaciones
 * entre actores y películas en la base de datos Sakila.
 *
 * Utiliza FilmActorDataContext para registrar, consultar,
 * actualizar y eliminar las relaciones.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class FilmActorController {

    /** Contexto encargado del acceso a las relaciones entre actores y películas. */
    private final FilmActorDataContext dataContext;

    /**
     * Construye el controlador e inicializa el contexto de datos.
     */
    public FilmActorController() {
        this.dataContext = new FilmActorDataContext();
    }

    /**
     * Registra una nueva relación entre un actor y una película.
     *
     * @param relacion relación que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrar(FilmActor relacion) throws SQLException {
        dataContext.post(relacion);
    }

    /**
     * Busca una relación mediante el identificador del actor
     * y el identificador de la película.
     *
     * @param actorId identificador del actor
     * @param filmId identificador de la película
     * @return relación encontrada o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public FilmActor buscar(int actorId, int filmId) throws SQLException {
        return dataContext.get(new Object[]{actorId, filmId});
    }

    /**
     * Obtiene todas las relaciones entre actores y películas.
     *
     * @return lista de relaciones registradas
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<FilmActor> listar() throws SQLException {
        return dataContext.get();
    }

    /**
     * Actualiza una relación existente.
     *
     * @param relacion relación con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizar(FilmActor relacion) throws SQLException {
        dataContext.put(relacion);
    }

    /**
     * Elimina una relación mediante los identificadores
     * del actor y de la película.
     *
     * @param actorId identificador del actor
     * @param filmId identificador de la película
     * @throws SQLException si la relación no existe o ocurre
     * un error durante la eliminación
     */
    public void eliminar(int actorId, int filmId) throws SQLException {
        FilmActor relacion = buscar(actorId, filmId);

        if (relacion == null) {
            throw new SQLException("No se encontró la relación entre el actor y la película.");
        }

        dataContext.delete(new Object[]{actorId, filmId});
    }
}

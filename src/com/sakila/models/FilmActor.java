
package com.sakila.models;

import java.time.LocalDateTime;

/**
 * Representa la relación entre un actor y una película
 * en la base de datos Sakila.
 *
 * Utiliza una clave primaria compuesta por el ID del actor
 * y el ID de la película.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class FilmActor extends Entity {

    /** Actor asociado a la película. */
    private Actor actor;

    /** Película asociada al actor. */
    private Film film;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Obtiene la clave primaria compuesta de la relación.
     *
     * @return arreglo con el ID del actor y el ID de la película
     */
    @Override
    public Object getId() {
        return new Object[] {
            actor.getActorId(),
            film.getFilmId()
        };
    }

    /**
     * Establece la clave primaria compuesta de la relación.
     *
     * Crea los objetos Actor y Film si todavía no existen.
     *
     * @param id arreglo que contiene el ID del actor y el ID de la película
     */
    @Override
    public void setId(Object id) {
        Object[] ids = (Object[]) id;

        if (actor == null) {
            actor = new Actor();
        }

        if (film == null) {
            film = new Film();
        }

        actor.setActorId((Integer) ids[0]);
        film.setFilmId((Integer) ids[1]);
    }

    /**
     * Obtiene el actor asociado.
     *
     * @return objeto Actor correspondiente
     */
    public Actor getActor() {
        return actor;
    }

    /**
     * Modifica el actor asociado.
     *
     * @param actor nuevo actor
     */
    public void setActor(Actor actor) {
        this.actor = actor;
    }

    /**
     * Obtiene la película asociada.
     *
     * @return objeto Film correspondiente
     */
    public Film getFilm() {
        return film;
    }

    /**
     * Modifica la película asociada.
     *
     * @param film nueva película
     */
    public void setFilm(Film film) {
        this.film = film;
    }

    /**
     * Obtiene la fecha de última actualización.
     *
     * @return fecha y hora de actualización
     */
    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    /**
     * Modifica la fecha de última actualización.
     *
     * @param lastUpdate nueva fecha de actualización
     */
    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}

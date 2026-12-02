
package com.sakila.models;

import java.time.LocalDateTime;

/**
 * Representa la relación entre una película y una categoría
 * en la base de datos Sakila.
 *
 * Utiliza una clave primaria compuesta por el ID de la categoría
 * y el ID de la película.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class FilmCategory extends Entity {

    /** Categoría asociada a la película. */
    private Category category;

    /** Película asociada a la categoría. */
    private Film film;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Obtiene la clave primaria compuesta de la relación.
     *
     * @return arreglo con el ID de la categoría y el ID de la película
     */
    @Override
    public Object getId() {
        return new Object[] {
            category.getCategoryId(),
            film.getFilmId()
        };
    }

    /**
     * Establece la clave primaria compuesta de la relación.
     *
     * Crea los objetos Category y Film si todavía no existen.
     *
     * @param id arreglo que contiene el ID de la categoría y el ID de la película
     */
    @Override
    public void setId(Object id) {
        Object[] ids = (Object[]) id;

        if (category == null) {
            category = new Category();
        }

        if (film == null) {
            film = new Film();
        }

        category.setCategoryId((Integer) ids[0]);
        film.setFilmId((Integer) ids[1]);
    }

    /**
     * Obtiene la categoría asociada.
     *
     * @return objeto Category correspondiente
     */
    public Category getCategory() {
        return category;
    }

    /**
     * Modifica la categoría asociada.
     *
     * @param category nueva categoría
     */
    public void setCategory(Category category) {
        this.category = category;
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

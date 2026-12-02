
package com.sakila.models;

/**
 * Representa el texto y la descripción de una película
 * registrados en la base de datos Sakila.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class FilmText extends Entity {

    /** Identificador de la película. */
    private int filmId;

    /** Título de la película. */
    private String title;

    /** Descripción de la película. */
    private String description;

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador de la película
     */
    @Override
    public Object getId() {
        return filmId;
    }

    /**
     * Establece el identificador de la película.
     *
     * @param id identificador de la película convertido a Integer
     */
    @Override
    public void setId(Object id) {
        filmId = (Integer) id;
    }

    /**
     * Obtiene el identificador de la película.
     *
     * @return ID de la película
     */
    public int getFilmId() {
        return filmId;
    }

    /**
     * Modifica el identificador de la película.
     *
     * @param filmId nuevo identificador
     */
    public void setFilmId(int filmId) {
        this.filmId = filmId;
    }

    /**
     * Obtiene el título de la película.
     *
     * @return título de la película
     */
    public String getTitle() {
        return title;
    }

    /**
     * Modifica el título de la película.
     *
     * @param title nuevo título
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Obtiene la descripción de la película.
     *
     * @return descripción de la película
     */
    public String getDescription() {
        return description;
    }

    /**
     * Modifica la descripción de la película.
     *
     * @param description nueva descripción
     */
    public void setDescription(String description) {
        this.description = description;
    }
}

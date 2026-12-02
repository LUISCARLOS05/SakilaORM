
package com.sakila.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Representa una película registrada en la base de datos Sakila.
 *
 * Contiene información sobre la película, sus características,
 * costos de alquiler y los idiomas asociados.
 *
 * @author SakilaORM
 * @version 1.0
 */
public final class Film extends Entity {

    /** Identificador único de la película. */
    private int filmId;

    /** Título de la película. */
    private String title;

    /** Descripción de la película. */
    private String description;

    /** Año de lanzamiento de la película. */
    private Integer releaseYear;

    /** Idioma principal de la película. */
    private Language language;

    /** Idioma original de la película. */
    private Language originalLanguage;

    /** Duración del alquiler en días. */
    private int rentalDuration;

    /** Tarifa de alquiler de la película. */
    private BigDecimal rentalRate;

    /** Duración de la película en minutos. */
    private Integer length;

    /** Costo de reemplazo de la película. */
    private BigDecimal replacementCost;

    /** Clasificación de edad de la película. */
    private String rating;

    /** Características especiales de la película. */
    private String specialFeatures;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Constructor vacío de Film.
     */
    public Film() {
    }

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
     * @param id identificador que se convertirá a entero
     */
    @Override
    public void setId(Object id) {
        this.filmId = ((Number) id).intValue();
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

    /**
     * Obtiene el año de lanzamiento.
     *
     * @return año de lanzamiento
     */
    public Integer getReleaseYear() {
        return releaseYear;
    }

    /**
     * Modifica el año de lanzamiento.
     *
     * @param releaseYear nuevo año de lanzamiento
     */
    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    /**
     * Obtiene el idioma principal de la película.
     *
     * @return objeto Language del idioma principal
     */
    public Language getLanguage() {
        return language;
    }

    /**
     * Modifica el idioma principal de la película.
     *
     * @param language nuevo idioma principal
     */
    public void setLanguage(Language language) {
        this.language = language;
    }

    /**
     * Obtiene el idioma original de la película.
     *
     * @return objeto Language del idioma original
     */
    public Language getOriginalLanguage() {
        return originalLanguage;
    }

    /**
     * Modifica el idioma original de la película.
     *
     * @param originalLanguage nuevo idioma original
     */
    public void setOriginalLanguage(Language originalLanguage) {
        this.originalLanguage = originalLanguage;
    }

    /**
     * Obtiene la duración del alquiler.
     *
     * @return duración del alquiler en días
     */
    public int getRentalDuration() {
        return rentalDuration;
    }

    /**
     * Modifica la duración del alquiler.
     *
     * @param rentalDuration nueva duración en días
     */
    public void setRentalDuration(int rentalDuration) {
        this.rentalDuration = rentalDuration;
    }

    /**
     * Obtiene la tarifa de alquiler.
     *
     * @return tarifa de alquiler
     */
    public BigDecimal getRentalRate() {
        return rentalRate;
    }

    /**
     * Modifica la tarifa de alquiler.
     *
     * @param rentalRate nueva tarifa
     */
    public void setRentalRate(BigDecimal rentalRate) {
        this.rentalRate = rentalRate;
    }

    /**
     * Obtiene la duración de la película.
     *
     * @return duración en minutos
     */
    public Integer getLength() {
        return length;
    }

    /**
     * Modifica la duración de la película.
     *
     * @param length nueva duración en minutos
     */
    public void setLength(Integer length) {
        this.length = length;
    }

    /**
     * Obtiene el costo de reemplazo.
     *
     * @return costo de reemplazo
     */
    public BigDecimal getReplacementCost() {
        return replacementCost;
    }

    /**
     * Modifica el costo de reemplazo.
     *
     * @param replacementCost nuevo costo de reemplazo
     */
    public void setReplacementCost(BigDecimal replacementCost) {
        this.replacementCost = replacementCost;
    }

    /**
     * Obtiene la clasificación de edad.
     *
     * @return clasificación de la película
     */
    public String getRating() {
        return rating;
    }

    /**
     * Modifica la clasificación de edad.
     *
     * @param rating nueva clasificación
     */
    public void setRating(String rating) {
        this.rating = rating;
    }

    /**
     * Obtiene las características especiales.
     *
     * @return características especiales
     */
    public String getSpecialFeatures() {
        return specialFeatures;
    }

    /**
     * Modifica las características especiales.
     *
     * @param specialFeatures nuevas características
     */
    public void setSpecialFeatures(String specialFeatures) {
        this.specialFeatures = specialFeatures;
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

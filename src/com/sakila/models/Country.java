
package com.sakila.models;

import java.time.LocalDateTime;

/**
 * Representa un país registrado en la base de datos Sakila.
 *
 * @author SakilaORM
 * @version 1.0
 */
public final class Country extends Entity {

    /** Identificador único del país. */
    private int countryId;

    /** Nombre del país. */
    private String country;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Constructor vacío de Country.
     */
    public Country() {
    }

    /**
     * Construye un país con todos sus datos.
     *
     * @param countryId identificador del país
     * @param country nombre del país
     * @param lastUpdate fecha de última actualización
     */
    public Country(int countryId, String country, LocalDateTime lastUpdate) {
        this.countryId = countryId;
        this.country = country;
        this.lastUpdate = lastUpdate;
    }

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador del país
     */
    @Override
    public Object getId() {
        return countryId;
    }

    /**
     * Establece el identificador del país.
     *
     * @param id identificador que se convertirá a entero
     */
    @Override
    public void setId(Object id) {
        this.countryId = ((Number) id).intValue();
    }

    /**
     * Obtiene el identificador del país.
     *
     * @return ID del país
     */
    public int getCountryId() {
        return countryId;
    }

    /**
     * Modifica el identificador del país.
     *
     * @param countryId nuevo identificador
     */
    public void setCountryId(int countryId) {
        this.countryId = countryId;
    }

    /**
     * Obtiene el nombre del país.
     *
     * @return nombre del país
     */
    public String getCountry() {
        return country;
    }

    /**
     * Modifica el nombre del país.
     *
     * @param country nuevo nombre
     */
    public void setCountry(String country) {
        this.country = country;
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

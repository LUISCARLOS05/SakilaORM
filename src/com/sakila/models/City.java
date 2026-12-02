
package com.sakila.models;

import java.time.LocalDateTime;

/**
 * Representa una ciudad registrada en la base de datos Sakila.
 *
 * Cada ciudad está asociada a un país mediante el objeto Country.
 *
 * @author SakilaORM
 * @version 1.0
 */
public final class City extends Entity {

    /** Identificador único de la ciudad. */
    private int cityId;

    /** Nombre de la ciudad. */
    private String city;

    /** País al que pertenece la ciudad. */
    private Country country;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Constructor vacío de City.
     */
    public City() {
    }

    /**
     * Construye una ciudad con todos sus datos.
     *
     * @param cityId identificador de la ciudad
     * @param city nombre de la ciudad
     * @param country país correspondiente
     * @param lastUpdate fecha de última actualización
     */
    public City(int cityId, String city, Country country,
                LocalDateTime lastUpdate) {
        this.cityId = cityId;
        this.city = city;
        this.country = country;
        this.lastUpdate = lastUpdate;
    }

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador de la ciudad
     */
    @Override
    public Object getId() {
        return cityId;
    }

    /**
     * Establece el identificador de la ciudad.
     *
     * @param id identificador que se convertirá a entero
     */
    @Override
    public void setId(Object id) {
        this.cityId = ((Number) id).intValue();
    }

    /**
     * Obtiene el identificador de la ciudad.
     *
     * @return ID de la ciudad
     */
    public int getCityId() {
        return cityId;
    }

    /**
     * Modifica el identificador de la ciudad.
     *
     * @param cityId nuevo identificador
     */
    public void setCityId(int cityId) {
        this.cityId = cityId;
    }

    /**
     * Obtiene el nombre de la ciudad.
     *
     * @return nombre de la ciudad
     */
    public String getCity() {
        return city;
    }

    /**
     * Modifica el nombre de la ciudad.
     *
     * @param city nuevo nombre
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Obtiene el país asociado a la ciudad.
     *
     * @return objeto Country correspondiente
     */
    public Country getCountry() {
        return country;
    }

    /**
     * Modifica el país asociado a la ciudad.
     *
     * @param country nuevo país
     */
    public void setCountry(Country country) {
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

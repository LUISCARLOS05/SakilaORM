
package com.sakila.models;

import java.time.LocalDateTime;

/**
 * Representa un idioma registrado en la base de datos Sakila.
 *
 * Se utiliza para identificar los idiomas disponibles
 * para las películas.
 *
 * @author SakilaORM
 * @version 1.0
 */
public final class Language extends Entity {

    /** Identificador único del idioma. */
    private int languageId;

    /** Nombre del idioma. */
    private String name;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Constructor vacío de Language.
     */
    public Language() {
    }

    /**
     * Construye un idioma con todos sus datos.
     *
     * @param languageId identificador del idioma
     * @param name nombre del idioma
     * @param lastUpdate fecha de última actualización
     */
    public Language(int languageId, String name,
                    LocalDateTime lastUpdate) {
        this.languageId = languageId;
        this.name = name;
        this.lastUpdate = lastUpdate;
    }

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador del idioma
     */
    @Override
    public Object getId() {
        return languageId;
    }

    /**
     * Establece el identificador del idioma.
     *
     * @param id identificador que se convertirá a entero
     */
    @Override
    public void setId(Object id) {
        this.languageId = ((Number) id).intValue();
    }

    /**
     * Obtiene el identificador del idioma.
     *
     * @return ID del idioma
     */
    public int getLanguageId() {
        return languageId;
    }

    /**
     * Modifica el identificador del idioma.
     *
     * @param languageId nuevo identificador
     */
    public void setLanguageId(int languageId) {
        this.languageId = languageId;
    }

    /**
     * Obtiene el nombre del idioma.
     *
     * @return nombre del idioma
     */
    public String getName() {
        return name;
    }

    /**
     * Modifica el nombre del idioma.
     *
     * @param name nuevo nombre
     */
    public void setName(String name) {
        this.name = name;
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

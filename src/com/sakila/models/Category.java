
package com.sakila.models;

import java.time.LocalDateTime;

/**
 * Representa una categoría de películas de la base de datos Sakila.
 *
 * @author SakilaORM
 * @version 1.0
 */
public final class Category extends Entity {

    /** Identificador único de la categoría. */
    private int categoryId;

    /** Nombre de la categoría. */
    private String name;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Constructor vacío de Category.
     */
    public Category() {
    }

    /**
     * Construye una categoría con todos sus datos.
     *
     * @param categoryId identificador de la categoría
     * @param name nombre de la categoría
     * @param lastUpdate fecha de última actualización
     */
    public Category(int categoryId, String name,
                    LocalDateTime lastUpdate) {
        this.categoryId = categoryId;
        this.name = name;
        this.lastUpdate = lastUpdate;
    }

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador de la categoría
     */
    @Override
    public Object getId() {
        return categoryId;
    }

    /**
     * Establece el identificador de la categoría.
     *
     * @param id identificador que se convertirá a entero
     */
    @Override
    public void setId(Object id) {
        this.categoryId = ((Number) id).intValue();
    }

    /**
     * Obtiene el identificador de la categoría.
     *
     * @return ID de la categoría
     */
    public int getCategoryId() {
        return categoryId;
    }

    /**
     * Modifica el identificador de la categoría.
     *
     * @param categoryId nuevo identificador
     */
    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    /**
     * Obtiene el nombre de la categoría.
     *
     * @return nombre de la categoría
     */
    public String getName() {
        return name;
    }

    /**
     * Modifica el nombre de la categoría.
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

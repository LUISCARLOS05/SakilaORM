
package com.sakila.models;

/**
 * Representa un registro de inventario de una película
 * en una tienda de la base de datos Sakila.
 *
 * @author SakilaORM
 * @version 1.0
 */
public final class Inventory extends Entity {

    /** Identificador único del registro de inventario. */
    private int inventoryId;

    /** Película registrada en el inventario. */
    private Film film;

    /** Identificador de la tienda donde se encuentra la película. */
    private int storeId;

    /**
     * Constructor vacío de Inventory.
     */
    public Inventory() {
    }

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador del inventario
     */
    @Override
    public Object getId() {
        return inventoryId;
    }

    /**
     * Establece el identificador del inventario.
     *
     * @param id identificador que se convertirá a entero
     */
    @Override
    public void setId(Object id) {
        this.inventoryId = ((Number) id).intValue();
    }

    /**
     * Obtiene el identificador del inventario.
     *
     * @return ID del inventario
     */
    public int getInventoryId() {
        return inventoryId;
    }

    /**
     * Modifica el identificador del inventario.
     *
     * @param inventoryId nuevo identificador
     */
    public void setInventoryId(int inventoryId) {
        this.inventoryId = inventoryId;
    }

    /**
     * Obtiene la película asociada al inventario.
     *
     * @return objeto Film correspondiente
     */
    public Film getFilm() {
        return film;
    }

    /**
     * Modifica la película asociada al inventario.
     *
     * @param film nueva película
     */
    public void setFilm(Film film) {
        this.film = film;
    }

    /**
     * Obtiene el identificador de la tienda.
     *
     * @return ID de la tienda
     */
    public int getStoreId() {
        return storeId;
    }

    /**
     * Modifica el identificador de la tienda.
     *
     * @param storeId nuevo identificador de tienda
     */
    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }
}

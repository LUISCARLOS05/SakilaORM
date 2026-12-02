
package com.sakila.models;

import java.time.LocalDateTime;

/**
 * Representa una tienda registrada en la base de datos Sakila.
 *
 * Contiene información sobre su gerente, dirección
 * y fecha de última actualización.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class Store extends Entity {

    /** Identificador único de la tienda. */
    private int storeId;

    /** Empleado que administra la tienda. */
    private Staff manager;

    /** Dirección donde se encuentra la tienda. */
    private Address address;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador de la tienda
     */
    @Override
    public Object getId() {
        return storeId;
    }

    /**
     * Establece el identificador de la tienda.
     *
     * @param id identificador de la tienda convertido a Integer
     */
    @Override
    public void setId(Object id) {
        this.storeId = (Integer) id;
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
     * @param storeId nuevo identificador
     */
    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }

    /**
     * Obtiene el gerente de la tienda.
     *
     * @return objeto Staff correspondiente al gerente
     */
    public Staff getManager() {
        return manager;
    }

    /**
     * Modifica el gerente de la tienda.
     *
     * @param manager nuevo gerente
     */
    public void setManager(Staff manager) {
        this.manager = manager;
    }

    /**
     * Obtiene la dirección de la tienda.
     *
     * @return objeto Address correspondiente
     */
    public Address getAddress() {
        return address;
    }

    /**
     * Modifica la dirección de la tienda.
     *
     * @param address nueva dirección
     */
    public void setAddress(Address address) {
        this.address = address;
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

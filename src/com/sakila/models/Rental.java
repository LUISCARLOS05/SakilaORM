
package com.sakila.models;

import java.time.LocalDateTime;

/**
 * Representa un alquiler de una película en la base de datos Sakila.
 *
 * Contiene información sobre el cliente, el inventario,
 * el empleado responsable y las fechas del alquiler.
 *
 * @author SakilaORM
 * @version 1.0
 */
public final class Rental extends Entity {

    /** Identificador único del alquiler. */
    private int rentalId;

    /** Fecha y hora en que se realizó el alquiler. */
    private LocalDateTime rentalDate;

    /** Registro de inventario asociado al alquiler. */
    private Inventory inventory;

    /** Cliente que realizó el alquiler. */
    private Customer customer;

    /** Identificador del empleado que registró el alquiler. */
    private int staffId;

    /** Fecha y hora de devolución de la película. */
    private LocalDateTime returnDate;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Constructor vacío de Rental.
     */
    public Rental() {
    }

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador del alquiler
     */
    @Override
    public Object getId() {
        return rentalId;
    }

    /**
     * Establece el identificador del alquiler.
     *
     * @param id identificador que se convertirá a entero
     */
    @Override
    public void setId(Object id) {
        this.rentalId = ((Number) id).intValue();
    }

    /**
     * Obtiene el identificador del alquiler.
     *
     * @return ID del alquiler
     */
    public int getRentalId() {
        return rentalId;
    }

    /**
     * Modifica el identificador del alquiler.
     *
     * @param rentalId nuevo identificador
     */
    public void setRentalId(int rentalId) {
        this.rentalId = rentalId;
    }

    /**
     * Obtiene la fecha en que se realizó el alquiler.
     *
     * @return fecha y hora del alquiler
     */
    public LocalDateTime getRentalDate() {
        return rentalDate;
    }

    /**
     * Modifica la fecha del alquiler.
     *
     * @param rentalDate nueva fecha del alquiler
     */
    public void setRentalDate(LocalDateTime rentalDate) {
        this.rentalDate = rentalDate;
    }

    /**
     * Obtiene el inventario asociado al alquiler.
     *
     * @return objeto Inventory correspondiente
     */
    public Inventory getInventory() {
        return inventory;
    }

    /**
     * Modifica el inventario asociado al alquiler.
     *
     * @param inventory nuevo registro de inventario
     */
    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    /**
     * Obtiene el cliente asociado al alquiler.
     *
     * @return objeto Customer correspondiente
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Modifica el cliente asociado al alquiler.
     *
     * @param customer nuevo cliente
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Obtiene el identificador del empleado.
     *
     * @return ID del empleado
     */
    public int getStaffId() {
        return staffId;
    }

    /**
     * Modifica el identificador del empleado.
     *
     * @param staffId nuevo identificador del empleado
     */
    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    /**
     * Obtiene la fecha de devolución.
     *
     * @return fecha y hora de devolución
     */
    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    /**
     * Modifica la fecha de devolución.
     *
     * @param returnDate nueva fecha de devolución
     */
    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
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

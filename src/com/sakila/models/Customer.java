
package com.sakila.models;

import java.time.LocalDateTime;

/**
 * Representa un cliente registrado en la base de datos Sakila.
 *
 * Contiene sus datos personales, estado de actividad
 * y la dirección asociada.
 *
 * @author SakilaORM
 * @version 1.0
 */
public final class Customer extends Entity {

    /** Identificador único del cliente. */
    private int customerId;

    /** Identificador de la tienda a la que pertenece. */
    private int storeId;

    /** Nombre del cliente. */
    private String firstName;

    /** Apellido del cliente. */
    private String lastName;

    /** Correo electrónico del cliente. */
    private String email;

    /** Dirección asociada al cliente. */
    private Address address;

    /** Indica si el cliente está activo. */
    private boolean active;

    /** Fecha de creación del registro del cliente. */
    private LocalDateTime createDate;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Constructor vacío de Customer.
     */
    public Customer() {
    }

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador del cliente
     */
    @Override
    public Object getId() {
        return customerId;
    }

    /**
     * Establece el identificador del cliente.
     *
     * @param id identificador que se convertirá a entero
     */
    @Override
    public void setId(Object id) {
        this.customerId = ((Number) id).intValue();
    }

    /**
     * Obtiene el identificador del cliente.
     *
     * @return ID del cliente
     */
    public int getCustomerId() {
        return customerId;
    }

    /**
     * Modifica el identificador del cliente.
     *
     * @param customerId nuevo identificador
     */
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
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

    /**
     * Obtiene el nombre del cliente.
     *
     * @return nombre del cliente
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Modifica el nombre del cliente.
     *
     * @param firstName nuevo nombre
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Obtiene el apellido del cliente.
     *
     * @return apellido del cliente
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Modifica el apellido del cliente.
     *
     * @param lastName nuevo apellido
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Obtiene el correo electrónico del cliente.
     *
     * @return correo electrónico
     */
    public String getEmail() {
        return email;
    }

    /**
     * Modifica el correo electrónico del cliente.
     *
     * @param email nuevo correo electrónico
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Obtiene la dirección asociada al cliente.
     *
     * @return objeto Address correspondiente
     */
    public Address getAddress() {
        return address;
    }

    /**
     * Modifica la dirección asociada al cliente.
     *
     * @param address nueva dirección
     */
    public void setAddress(Address address) {
        this.address = address;
    }

    /**
     * Comprueba si el cliente está activo.
     *
     * @return true si está activo; false en caso contrario
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Modifica el estado de actividad del cliente.
     *
     * @param active nuevo estado de actividad
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Obtiene la fecha de creación del cliente.
     *
     * @return fecha de creación
     */
    public LocalDateTime getCreateDate() {
        return createDate;
    }

    /**
     * Modifica la fecha de creación del cliente.
     *
     * @param createDate nueva fecha de creación
     */
    public void setCreateDate(LocalDateTime createDate) {
        this.createDate = createDate;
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

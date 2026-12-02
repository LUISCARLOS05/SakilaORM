
package com.sakila.models;

import java.time.LocalDateTime;

/**
 * Representa un empleado registrado en la base de datos Sakila.
 *
 * Contiene información personal, datos de acceso,
 * dirección y tienda a la que pertenece.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class Staff extends Entity {

    /** Identificador único del empleado. */
    private int staffId;

    /** Nombre del empleado. */
    private String firstName;

    /** Apellido del empleado. */
    private String lastName;

    /** Dirección asociada al empleado. */
    private Address address;

    /** Fotografía del empleado almacenada como bytes. */
    private byte[] picture;

    /** Correo electrónico del empleado. */
    private String email;

    /** Identificador de la tienda donde trabaja. */
    private int storeId;

    /** Indica si el empleado está activo. */
    private boolean active;

    /** Nombre de usuario para acceder al sistema. */
    private String username;

    /** Contraseña de acceso del empleado. */
    private String password;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador del empleado
     */
    @Override
    public Object getId() {
        return staffId;
    }

    /**
     * Establece el identificador del empleado.
     *
     * @param id identificador del empleado convertido a Integer
     */
    @Override
    public void setId(Object id) {
        this.staffId = (Integer) id;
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
     * @param staffId nuevo identificador
     */
    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    /**
     * Obtiene el nombre del empleado.
     *
     * @return nombre del empleado
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Modifica el nombre del empleado.
     *
     * @param firstName nuevo nombre
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Obtiene el apellido del empleado.
     *
     * @return apellido del empleado
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Modifica el apellido del empleado.
     *
     * @param lastName nuevo apellido
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Obtiene la dirección asociada al empleado.
     *
     * @return objeto Address correspondiente
     */
    public Address getAddress() {
        return address;
    }

    /**
     * Modifica la dirección asociada al empleado.
     *
     * @param address nueva dirección
     */
    public void setAddress(Address address) {
        this.address = address;
    }

    /**
     * Obtiene la fotografía del empleado.
     *
     * @return arreglo de bytes de la fotografía
     */
    public byte[] getPicture() {
        return picture;
    }

    /**
     * Modifica la fotografía del empleado.
     *
     * @param picture nueva fotografía en bytes
     */
    public void setPicture(byte[] picture) {
        this.picture = picture;
    }

    /**
     * Obtiene el correo electrónico del empleado.
     *
     * @return correo electrónico
     */
    public String getEmail() {
        return email;
    }

    /**
     * Modifica el correo electrónico del empleado.
     *
     * @param email nuevo correo electrónico
     */
    public void setEmail(String email) {
        this.email = email;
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
     * Comprueba si el empleado está activo.
     *
     * @return true si está activo; false en caso contrario
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Modifica el estado de actividad del empleado.
     *
     * @param active nuevo estado de actividad
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Obtiene el nombre de usuario.
     *
     * @return nombre de usuario
     */
    public String getUsername() {
        return username;
    }

    /**
     * Modifica el nombre de usuario.
     *
     * @param username nuevo nombre de usuario
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Obtiene la contraseña del empleado.
     *
     * @return contraseña
     */
    public String getPassword() {
        return password;
    }

    /**
     * Modifica la contraseña del empleado.
     *
     * @param password nueva contraseña
     */
    public void setPassword(String password) {
        this.password = password;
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

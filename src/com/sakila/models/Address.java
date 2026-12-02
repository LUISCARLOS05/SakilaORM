
package com.sakila.models;

import java.time.LocalDateTime;

/**
 * Representa una dirección registrada en la base de datos Sakila.
 *
 * Contiene información de ubicación y una referencia al objeto City.
 *
 * @author SakilaORM
 * @version 1.0
 */
public final class Address extends Entity {

    /** Identificador único de la dirección. */
    private int addressId;

    /** Dirección principal. */
    private String address;

    /** Información adicional de la dirección. */
    private String address2;

    /** Distrito o sector de la dirección. */
    private String district;

    /** Ciudad a la que pertenece la dirección. */
    private City city;

    /** Código postal. */
    private String postalCode;

    /** Número telefónico asociado. */
    private String phone;

    /** Ubicación geográfica de la dirección. */
    private String location;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Constructor vacío de Address.
     */
    public Address() {
    }

    /**
     * Construye una dirección con todos sus datos.
     *
     * @param addressId identificador de la dirección
     * @param address dirección principal
     * @param address2 información adicional
     * @param district distrito o sector
     * @param city ciudad correspondiente
     * @param postalCode código postal
     * @param phone número telefónico
     * @param location ubicación geográfica
     * @param lastUpdate fecha de última actualización
     */
    public Address(int addressId, String address, String address2,
                   String district, City city, String postalCode,
                   String phone, String location,
                   LocalDateTime lastUpdate) {
        this.addressId = addressId;
        this.address = address;
        this.address2 = address2;
        this.district = district;
        this.city = city;
        this.postalCode = postalCode;
        this.phone = phone;
        this.location = location;
        this.lastUpdate = lastUpdate;
    }

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador de la dirección
     */
    @Override
    public Object getId() {
        return addressId;
    }

    /**
     * Establece el identificador de la dirección.
     *
     * @param id identificador que se convertirá a entero
     */
    @Override
    public void setId(Object id) {
        this.addressId = ((Number) id).intValue();
    }

    /**
     * Obtiene el identificador de la dirección.
     *
     * @return ID de la dirección
     */
    public int getAddressId() {
        return addressId;
    }

    /**
     * Modifica el identificador de la dirección.
     *
     * @param addressId nuevo identificador
     */
    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    /**
     * Obtiene la dirección principal.
     *
     * @return dirección principal
     */
    public String getAddress() {
        return address;
    }

    /**
     * Modifica la dirección principal.
     *
     * @param address nueva dirección
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Obtiene la información adicional de la dirección.
     *
     * @return información adicional
     */
    public String getAddress2() {
        return address2;
    }

    /**
     * Modifica la información adicional de la dirección.
     *
     * @param address2 nueva información adicional
     */
    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    /**
     * Obtiene el distrito o sector.
     *
     * @return distrito
     */
    public String getDistrict() {
        return district;
    }

    /**
     * Modifica el distrito o sector.
     *
     * @param district nuevo distrito
     */
    public void setDistrict(String district) {
        this.district = district;
    }

    /**
     * Obtiene la ciudad asociada.
     *
     * @return objeto City correspondiente
     */
    public City getCity() {
        return city;
    }

    /**
     * Modifica la ciudad asociada.
     *
     * @param city nueva ciudad
     */
    public void setCity(City city) {
        this.city = city;
    }

    /**
     * Obtiene el código postal.
     *
     * @return código postal
     */
    public String getPostalCode() {
        return postalCode;
    }

    /**
     * Modifica el código postal.
     *
     * @param postalCode nuevo código postal
     */
    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    /**
     * Obtiene el número telefónico.
     *
     * @return número telefónico
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Modifica el número telefónico.
     *
     * @param phone nuevo número telefónico
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Obtiene la ubicación geográfica.
     *
     * @return ubicación
     */
    public String getLocation() {
        return location;
    }

    /**
     * Modifica la ubicación geográfica.
     *
     * @param location nueva ubicación
     */
    public void setLocation(String location) {
        this.location = location;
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

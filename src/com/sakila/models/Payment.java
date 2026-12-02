
package com.sakila.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Representa un pago realizado por un cliente
 * en la base de datos Sakila.
 *
 * Contiene información del cliente, empleado, alquiler,
 * importe y fechas del pago.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class Payment extends Entity {

    /** Identificador único del pago. */
    private int paymentId;

    /** Cliente que realizó el pago. */
    private Customer customer;

    /** Identificador del empleado que registró el pago. */
    private int staffId;

    /** Alquiler relacionado con el pago. */
    private Rental rental;

    /** Importe del pago. */
    private BigDecimal amount;

    /** Fecha y hora en que se realizó el pago. */
    private LocalDateTime paymentDate;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador del pago
     */
    @Override
    public Object getId() {
        return paymentId;
    }

    /**
     * Establece el identificador del pago.
     *
     * @param id identificador que se convertirá a entero
     */
    @Override
    public void setId(Object id) {
        this.paymentId = ((Number) id).intValue();
    }

    /**
     * Obtiene el identificador del pago.
     *
     * @return ID del pago
     */
    public int getPaymentId() {
        return paymentId;
    }

    /**
     * Modifica el identificador del pago.
     *
     * @param paymentId nuevo identificador
     */
    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    /**
     * Obtiene el cliente asociado al pago.
     *
     * @return objeto Customer correspondiente
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Modifica el cliente asociado al pago.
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
     * Obtiene el alquiler asociado al pago.
     *
     * @return objeto Rental correspondiente
     */
    public Rental getRental() {
        return rental;
    }

    /**
     * Modifica el alquiler asociado al pago.
     *
     * @param rental nuevo alquiler
     */
    public void setRental(Rental rental) {
        this.rental = rental;
    }

    /**
     * Obtiene el importe del pago.
     *
     * @return importe del pago
     */
    public BigDecimal getAmount() {
        return amount;
    }

    /**
     * Modifica el importe del pago.
     *
     * @param amount nuevo importe
     */
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    /**
     * Obtiene la fecha del pago.
     *
     * @return fecha y hora del pago
     */
    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    /**
     * Modifica la fecha del pago.
     *
     * @param paymentDate nueva fecha del pago
     */
    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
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

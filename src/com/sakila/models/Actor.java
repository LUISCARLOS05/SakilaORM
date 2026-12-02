
package com.sakila.models;

import java.time.LocalDateTime;

/**
 * Representa un actor registrado en la base de datos Sakila.
 *
 * Hereda de Entity y permite administrar la información
 * básica de cada actor.
 *
 * @author SakilaORM
 * @version 1.0
 */
public final class Actor extends Entity {

    /** Identificador único del actor. */
    private int actorId;

    /** Nombre del actor. */
    private String firstName;

    /** Apellido del actor. */
    private String lastName;

    /** Fecha y hora de la última actualización. */
    private LocalDateTime lastUpdate;

    /**
     * Constructor vacío de Actor.
     */
    public Actor() {
    }

    /**
     * Construye un actor con todos sus datos.
     *
     * @param actorId identificador del actor
     * @param firstName nombre del actor
     * @param lastName apellido del actor
     * @param lastUpdate fecha de última actualización
     */
    public Actor(int actorId, String firstName, String lastName,
                 LocalDateTime lastUpdate) {
        this.actorId = actorId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.lastUpdate = lastUpdate;
    }

    /**
     * Obtiene el identificador heredado de Entity.
     *
     * @return identificador del actor
     */
    @Override
    public Object getId() {
        return actorId;
    }

    /**
     * Establece el identificador del actor.
     *
     * @param id identificador que se convertirá a entero
     */
    @Override
    public void setId(Object id) {
        this.actorId = ((Number) id).intValue();
    }

    /**
     * Obtiene el identificador del actor.
     *
     * @return ID del actor
     */
    public int getActorId() {
        return actorId;
    }

    /**
     * Modifica el identificador del actor.
     *
     * @param actorId nuevo identificador
     */
    public void setActorId(int actorId) {
        this.actorId = actorId;
    }

    /**
     * Obtiene el nombre del actor.
     *
     * @return nombre del actor
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Modifica el nombre del actor.
     *
     * @param firstName nuevo nombre
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Obtiene el apellido del actor.
     *
     * @return apellido del actor
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Modifica el apellido del actor.
     *
     * @param lastName nuevo apellido
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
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

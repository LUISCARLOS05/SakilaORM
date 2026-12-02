
package com.sakila.models;

/**
 * Clase padre abstracta de todas las entidades del sistema Sakila.
 *
 * Define los métodos comunes para obtener y establecer
 * el identificador de cada entidad.
 *
 * @author SakilaORM
 * @version 1.0
 */
public abstract class Entity {

    /**
     * Obtiene la clave primaria de la entidad.
     *
     * @return identificador del registro
     */
    public abstract Object getId();

    /**
     * Establece la clave primaria de la entidad.
     *
     * @param id identificador del registro
     */
    public abstract void setId(Object id);

}

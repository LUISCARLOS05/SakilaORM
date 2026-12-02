
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.StaffDataContext;
import com.sakila.models.Staff;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con los empleados de la base de datos Sakila.
 *
 * Se comunica con StaffDataContext para registrar, consultar,
 * actualizar y eliminar o desactivar empleados.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class StaffController {

    /** Contexto encargado del acceso a los datos de empleados. */
    private final StaffDataContext dataContext;

    /**
     * Construye el controlador e inicializa el contexto de datos.
     */
    public StaffController() {
        this.dataContext = new StaffDataContext();
    }

    /**
     * Registra un nuevo empleado.
     *
     * @param empleado empleado que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrar(Staff empleado) throws SQLException {
        dataContext.post(empleado);
    }

    /**
     * Busca un empleado mediante su identificador.
     *
     * @param id identificador del empleado
     * @return empleado encontrado o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Staff buscar(int id) throws SQLException {
        return dataContext.get(id);
    }

    /**
     * Obtiene todos los empleados registrados.
     *
     * @return lista de empleados
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<Staff> listar() throws SQLException {
        return dataContext.get();
    }

    /**
     * Actualiza los datos de un empleado existente.
     *
     * @param empleado empleado con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizar(Staff empleado) throws SQLException {
        dataContext.put(empleado);
    }

    /**
     * Elimina o desactiva un empleado mediante su identificador,
     * según el comportamiento definido en StaffDataContext.
     *
     * @param id identificador del empleado
     * @throws SQLException si el empleado no existe o ocurre
     * un error durante la operación
     */
    public void eliminar(int id) throws SQLException {
        Staff empleado = dataContext.get(id);

        if (empleado == null) {
            throw new SQLException("No se encontro el empleado.");
        }

        dataContext.delete(id);
    }

    /**
     * Desactiva un empleado utilizando el método de eliminación.
     *
     * @param id identificador del empleado que se desea desactivar
     * @throws SQLException si el empleado no existe o ocurre
     * un error durante la operación
     */
    public void desactivar(int id) throws SQLException {
        eliminar(id);
    }

}

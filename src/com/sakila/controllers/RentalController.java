
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.RentalDataContext;
import com.sakila.models.Rental;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con los alquileres de la base de datos Sakila.
 *
 * Se comunica con RentalDataContext para registrar,
 * consultar, actualizar y eliminar alquileres.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class RentalController {

    /** Contexto encargado del acceso a los datos de alquileres. */
    private final RentalDataContext dataContext;

    /**
     * Construye el controlador e inicializa el contexto de datos.
     */
    public RentalController() {
        this.dataContext = new RentalDataContext();
    }

    /**
     * Registra un nuevo alquiler.
     *
     * @param alquiler alquiler que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrar(Rental alquiler) throws SQLException {
        dataContext.post(alquiler);
    }

    /**
     * Busca un alquiler mediante su identificador.
     *
     * @param id identificador del alquiler
     * @return alquiler encontrado o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Rental buscar(int id) throws SQLException {
        return dataContext.get(id);
    }

    /**
     * Obtiene todos los alquileres registrados.
     *
     * @return lista de alquileres
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<Rental> listar() throws SQLException {
        return dataContext.get();
    }

    /**
     * Actualiza los datos de un alquiler existente.
     *
     * @param alquiler alquiler con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizar(Rental alquiler) throws SQLException {
        dataContext.put(alquiler);
    }

    /**
     * Elimina un alquiler mediante su identificador.
     *
     * @param id identificador del alquiler que se desea eliminar
     * @throws SQLException si el alquiler no existe o ocurre
     * un error durante la eliminación
     */
    public void eliminar(int id) throws SQLException {
        Rental alquiler = dataContext.get(id);

        if (alquiler == null) {
            throw new SQLException("No se encontró el alquiler.");
        }

        dataContext.delete(id);
    }
}

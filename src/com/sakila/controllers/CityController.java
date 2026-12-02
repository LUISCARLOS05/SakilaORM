
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.CityDataContext;
import com.sakila.models.City;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con las ciudades de la base de datos Sakila.
 *
 * Se comunica con CityDataContext para gestionar
 * los registros de ciudades.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class CityController {

    /** Contexto encargado del acceso a los datos de ciudades. */
    private final CityDataContext contexto;

    /**
     * Construye el controlador e inicializa su contexto de datos.
     */
    public CityController() {
        contexto = new CityDataContext();
    }

    /**
     * Obtiene todas las ciudades registradas.
     *
     * @return lista de ciudades
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<City> listarCiudades() throws SQLException {
        return contexto.get();
    }

    /**
     * Busca una ciudad mediante su identificador.
     *
     * @param id identificador de la ciudad
     * @return ciudad encontrada o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public City buscarCiudad(int id) throws SQLException {
        return contexto.get(id);
    }

    /**
     * Registra una nueva ciudad.
     *
     * @param ciudad ciudad que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrarCiudad(City ciudad) throws SQLException {
        contexto.post(ciudad);
    }

    /**
     * Actualiza los datos de una ciudad existente.
     *
     * @param ciudad ciudad con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizarCiudad(City ciudad) throws SQLException {
        contexto.put(ciudad);
    }

    /**
     * Elimina una ciudad mediante su identificador.
     *
     * @param id identificador de la ciudad que se desea eliminar
     * @throws SQLException si la ciudad no existe o ocurre
     * un error durante la eliminación
     */
    public void eliminarCiudad(int id) throws SQLException {
        City ciudad = contexto.get(id);

        if (ciudad == null) {
            throw new SQLException("No se encontró la ciudad.");
        }

        contexto.delete(id);
    }
}

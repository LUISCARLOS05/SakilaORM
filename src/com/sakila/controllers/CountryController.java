
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.CountryDataContext;
import com.sakila.models.Country;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con los países de la base de datos Sakila.
 *
 * Se comunica con CountryDataContext para gestionar
 * los registros de países.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class CountryController {

    /** Contexto encargado del acceso a los datos de países. */
    private final CountryDataContext contexto;

    /**
     * Construye el controlador e inicializa su contexto de datos.
     */
    public CountryController() {
        contexto = new CountryDataContext();
    }

    /**
     * Obtiene todos los países registrados.
     *
     * @return lista de países
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<Country> listarPaises() throws SQLException {
        return contexto.get();
    }

    /**
     * Busca un país mediante su identificador.
     *
     * @param id identificador del país
     * @return país encontrado o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Country buscarPais(int id) throws SQLException {
        return contexto.get(id);
    }

    /**
     * Registra un nuevo país.
     *
     * @param pais país que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrarPais(Country pais) throws SQLException {
        contexto.post(pais);
    }

    /**
     * Actualiza los datos de un país existente.
     *
     * @param pais país con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizarPais(Country pais) throws SQLException {
        contexto.put(pais);
    }

    /**
     * Elimina un país mediante su identificador.
     *
     * @param id identificador del país que se desea eliminar
     * @throws SQLException si el país no existe o ocurre
     * un error durante la eliminación
     */
    public void eliminarPais(int id) throws SQLException {
        Country pais = contexto.get(id);

        if (pais == null) {
            throw new SQLException("No se encontró el país.");
        }

        contexto.delete(id);
    }
}

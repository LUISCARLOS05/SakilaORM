
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.StoreDataContext;
import com.sakila.models.Store;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con las tiendas de la base de datos Sakila.
 *
 * Se comunica con StoreDataContext para registrar, consultar,
 * actualizar y eliminar tiendas.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class StoreController {

    /** Contexto encargado del acceso a los datos de las tiendas. */
    private final StoreDataContext dataContext;

    /**
     * Construye el controlador e inicializa el contexto de datos.
     */
    public StoreController() {
        this.dataContext = new StoreDataContext();
    }

    /**
     * Registra una nueva tienda.
     *
     * @param tienda tienda que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrar(Store tienda) throws SQLException {
        dataContext.post(tienda);
    }

    /**
     * Busca una tienda mediante su identificador.
     *
     * @param id identificador de la tienda
     * @return tienda encontrada o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Store buscar(int id) throws SQLException {
        return dataContext.get(id);
    }

    /**
     * Obtiene todas las tiendas registradas.
     *
     * @return lista de tiendas
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<Store> listar() throws SQLException {
        return dataContext.get();
    }

    /**
     * Actualiza los datos de una tienda existente.
     *
     * @param tienda tienda con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizar(Store tienda) throws SQLException {
        dataContext.put(tienda);
    }

    /**
     * Elimina una tienda mediante su identificador.
     *
     * @param id identificador de la tienda que se desea eliminar
     * @throws SQLException si ocurre un error durante la eliminación
     */
    public void eliminar(int id) throws SQLException {
        dataContext.delete(id);
    }

}

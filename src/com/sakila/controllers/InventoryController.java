
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.InventoryDataContext;
import com.sakila.models.Inventory;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con el inventario de películas de Sakila.
 *
 * Se comunica con InventoryDataContext para registrar,
 * consultar, actualizar y eliminar registros de inventario.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class InventoryController {

    /** Contexto encargado del acceso a los datos del inventario. */
    private final InventoryDataContext dataContext;

    /**
     * Construye el controlador e inicializa el contexto de datos.
     */
    public InventoryController() {
        this.dataContext = new InventoryDataContext();
    }

    /**
     * Registra un nuevo elemento en el inventario.
     *
     * @param inventario registro de inventario que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrar(Inventory inventario) throws SQLException {
        dataContext.post(inventario);
    }

    /**
     * Busca un registro de inventario mediante su identificador.
     *
     * @param id identificador del registro de inventario
     * @return registro encontrado o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Inventory buscar(int id) throws SQLException {
        return dataContext.get(id);
    }

    /**
     * Obtiene todos los registros de inventario.
     *
     * @return lista de registros de inventario
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<Inventory> listar() throws SQLException {
        return dataContext.get();
    }

    /**
     * Actualiza un registro de inventario existente.
     *
     * @param inventario registro con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizar(Inventory inventario) throws SQLException {
        dataContext.put(inventario);
    }

    /**
     * Elimina un registro de inventario mediante su identificador.
     *
     * @param id identificador del registro que se desea eliminar
     * @throws SQLException si el registro no existe o ocurre
     * un error durante la eliminación
     */
    public void eliminar(int id) throws SQLException {
        Inventory inventario = dataContext.get(id);

        if (inventario == null) {
            throw new SQLException("No se encontró el registro de inventario.");
        }

        dataContext.delete(id);
    }

    /**
     * Registra un elemento del inventario utilizando el nombre
     * alternativo del método.
     *
     * @param inventario registro de inventario que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrarInventario(Inventory inventario) throws SQLException {
        registrar(inventario);
    }

    /**
     * Busca un registro de inventario mediante su identificador.
     *
     * @param id identificador del registro
     * @return registro encontrado o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Inventory buscarInventario(int id) throws SQLException {
        return buscar(id);
    }

    /**
     * Obtiene todos los registros de inventario.
     *
     * @return lista de registros de inventario
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<Inventory> listarInventario() throws SQLException {
        return listar();
    }

    /**
     * Actualiza un registro de inventario.
     *
     * @param inventario registro con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizarInventario(Inventory inventario) throws SQLException {
        actualizar(inventario);
    }

    /**
     * Elimina un registro de inventario mediante su identificador.
     *
     * @param id identificador del registro que se desea eliminar
     * @throws SQLException si ocurre un error durante la eliminación
     */
    public void eliminarInventario(int id) throws SQLException {
        eliminar(id);
    }
}

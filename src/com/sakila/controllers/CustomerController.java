
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.CustomerDataContext;
import com.sakila.models.Customer;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con los clientes de la base de datos Sakila.
 *
 * Se comunica con CustomerDataContext para registrar,
 * consultar, actualizar y eliminar clientes.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class CustomerController {

    /** Contexto encargado del acceso a los datos de clientes. */
    private final CustomerDataContext dataContext;

    /**
     * Construye el controlador e inicializa el contexto de datos.
     */
    public CustomerController() {
        this.dataContext = new CustomerDataContext();
    }

    /**
     * Registra un nuevo cliente.
     *
     * @param cliente cliente que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrar(Customer cliente) throws SQLException {
        dataContext.post(cliente);
    }

    /**
     * Busca un cliente mediante su identificador.
     *
     * @param id identificador del cliente
     * @return cliente encontrado o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Customer buscar(int id) throws SQLException {
        return dataContext.get(id);
    }

    /**
     * Obtiene la lista de clientes registrados.
     *
     * @return lista de clientes
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<Customer> listar() throws SQLException {
        return dataContext.get();
    }

    /**
     * Actualiza los datos de un cliente existente.
     *
     * @param cliente cliente con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizar(Customer cliente) throws SQLException {
        dataContext.put(cliente);
    }

    /**
     * Elimina un cliente mediante su identificador.
     *
     * @param id identificador del cliente que se desea eliminar
     * @throws SQLException si el cliente no existe o ocurre
     * un error durante la eliminación
     */
    public void eliminar(int id) throws SQLException {
        Customer cliente = dataContext.get(id);

        if (cliente == null) {
            throw new SQLException("No se encontro el cliente.");
        }

        dataContext.delete(id);
    }

}

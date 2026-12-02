
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.AddressDataContext;
import com.sakila.models.Address;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con las direcciones de Sakila.
 *
 * Conecta las solicitudes del sistema con AddressDataContext
 * para realizar las operaciones CRUD.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class AddressController {

    /** Contexto encargado del acceso a los datos de direcciones. */
    private final AddressDataContext contexto;

    /**
     * Construye el controlador e inicializa su contexto de datos.
     */
    public AddressController() {
        contexto = new AddressDataContext();
    }

    /**
     * Obtiene todas las direcciones registradas.
     *
     * @return lista de direcciones
     * @throws SQLException si ocurre un error al consultar la base de datos
     */
    public List<Address> listarDirecciones() throws SQLException {
        return contexto.get();
    }

    /**
     * Busca una dirección mediante su identificador.
     *
     * @param id identificador de la dirección
     * @return dirección encontrada
     * @throws SQLException si ocurre un error al consultar la base de datos
     */
    public Address buscarDireccion(int id) throws SQLException {
        return contexto.get(id);
    }

    /**
     * Registra una nueva dirección.
     *
     * @param direccion dirección que se desea registrar
     * @throws SQLException si ocurre un error al insertar los datos
     */
    public void registrarDireccion(Address direccion) throws SQLException {
        contexto.post(direccion);
    }

    /**
     * Actualiza los datos de una dirección existente.
     *
     * @param direccion dirección con los datos actualizados
     * @throws SQLException si ocurre un error al actualizar los datos
     */
    public void actualizarDireccion(Address direccion) throws SQLException {
        contexto.put(direccion);
    }

    /**
     * Elimina una dirección mediante su identificador.
     *
     * @param id identificador de la dirección que se desea eliminar
     * @throws SQLException si la dirección no existe o ocurre un error
     * durante la eliminación
     */
    public void eliminarDireccion(int id) throws SQLException {
        Address direccion = contexto.get(id);

        if (direccion == null) {
            throw new SQLException("No se encontró la dirección.");
        }

        contexto.delete(id);
    }
}

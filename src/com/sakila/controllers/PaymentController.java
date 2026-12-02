
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.PaymentDataContext;
import com.sakila.models.Payment;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con los pagos de la base de datos Sakila.
 *
 * Se comunica con PaymentDataContext para registrar,
 * consultar, actualizar y eliminar pagos.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PaymentController {

    /** Contexto encargado del acceso a los datos de pagos. */
    private final PaymentDataContext dataContext;

    /**
     * Construye el controlador e inicializa el contexto de datos.
     */
    public PaymentController() {
        this.dataContext = new PaymentDataContext();
    }

    /**
     * Registra un nuevo pago.
     *
     * @param pago pago que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrar(Payment pago) throws SQLException {
        dataContext.post(pago);
    }

    /**
     * Busca un pago mediante su identificador.
     *
     * @param id identificador del pago
     * @return pago encontrado o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Payment buscar(int id) throws SQLException {
        return dataContext.get(id);
    }

    /**
     * Obtiene todos los pagos registrados.
     *
     * @return lista de pagos
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<Payment> listar() throws SQLException {
        return dataContext.get();
    }

    /**
     * Actualiza los datos de un pago existente.
     *
     * @param pago pago con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizar(Payment pago) throws SQLException {
        dataContext.put(pago);
    }

    /**
     * Elimina un pago mediante su identificador.
     *
     * @param id identificador del pago que se desea eliminar
     * @throws SQLException si ocurre un error durante la eliminación
     */
    public void eliminar(int id) throws SQLException {
        dataContext.delete(id);
    }

}

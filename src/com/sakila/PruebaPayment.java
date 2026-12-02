
package com.sakila;

import java.sql.SQLException;
import java.util.List;

import com.sakila.controllers.PaymentController;
import com.sakila.models.Payment;

/**
 * Clase de prueba encargada de consultar y mostrar
 * los pagos registrados en la base de datos Sakila.
 *
 * Utiliza PaymentController para obtener los pagos
 * y presentar sus identificadores, clientes, montos
 * y empleados responsables.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaPayment {

    /**
     * Método principal que ejecuta la consulta de pagos,
     * muestra el total y presenta los primeros diez registros.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        PaymentController controller = new PaymentController();

        try {

            List<Payment> pagos = controller.listar();

            System.out.println("Total de pagos: " + pagos.size());

            for (int i = 0; i < Math.min(10, pagos.size()); i++) {

                Payment pago = pagos.get(i);

                System.out.println(
                    "Pago: " + pago.getPaymentId() +
                    " | Cliente: " + pago.getCustomer().getFirstName() +
                    " " + pago.getCustomer().getLastName() +
                    " | Monto: " + pago.getAmount() +
                    " | Empleado: " + pago.getStaffId()
                );

            }

        } catch (SQLException e) {

            System.out.println("Error al consultar pagos: " + e.getMessage());

        }

    }

}

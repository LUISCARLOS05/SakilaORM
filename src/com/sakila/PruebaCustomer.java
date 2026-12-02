
package com.sakila;

import java.sql.SQLException;
import java.util.List;

import com.sakila.controllers.CustomerController;
import com.sakila.models.Customer;

/**
 * Clase de prueba encargada de consultar y mostrar
 * los clientes registrados en la base de datos Sakila.
 *
 * Utiliza CustomerController para obtener la lista
 * de clientes y presentar sus datos principales.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaCustomer {

    /**
     * Método principal que ejecuta la consulta de clientes,
     * muestra el total y presenta los primeros diez registros.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        CustomerController controller = new CustomerController();

        try {

            List<Customer> clientes = controller.listar();

            System.out.println("Total de clientes: " + clientes.size());

            for (int i = 0; i < Math.min(10, clientes.size()); i++) {

                Customer cliente = clientes.get(i);

                System.out.println(
                    cliente.getCustomerId() + " - " +
                    cliente.getFirstName() + " " +
                    cliente.getLastName() + " - " +
                    cliente.getEmail()
                );

            }

        } catch (SQLException e) {

            System.out.println("Error al consultar clientes: " + e.getMessage());

        }

    }

}

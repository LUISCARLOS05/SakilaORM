
package com.sakila;

import java.sql.SQLException;
import java.util.List;

import com.sakila.controllers.RentalController;
import com.sakila.models.Rental;

/**
 * Clase de prueba encargada de consultar y mostrar
 * los alquileres registrados en la base de datos Sakila.
 *
 * Utiliza RentalController para obtener los alquileres
 * y presentar sus películas, clientes y empleados.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaRental {

    /**
     * Método principal que ejecuta la consulta de alquileres,
     * muestra el total y presenta los primeros diez registros.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        RentalController controller = new RentalController();

        try {

            List<Rental> alquileres = controller.listar();

            System.out.println("Total de alquileres: " + alquileres.size());

            for (int i = 0; i < Math.min(10, alquileres.size()); i++) {

                Rental alquiler = alquileres.get(i);

                System.out.println(
                    "Alquiler: " + alquiler.getRentalId() +
                    " | Película: " + alquiler.getInventory().getFilm().getTitle() +
                    " | Cliente: " + alquiler.getCustomer().getFirstName() +
                    " " + alquiler.getCustomer().getLastName() +
                    " | Empleado: " + alquiler.getStaffId()
                );

            }

        } catch (SQLException e) {

            System.out.println("Error al consultar alquileres: " + e.getMessage());

        }

    }

}

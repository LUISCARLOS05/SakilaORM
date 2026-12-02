
package com.sakila;

import java.sql.SQLException;

import com.sakila.controllers.CityController;
import com.sakila.models.City;

/**
 * Clase de prueba encargada de verificar la operación
 * de eliminación de ciudades en la base de datos Sakila.
 *
 * Utiliza CityController para eliminar una ciudad
 * y comprobar posteriormente si todavía existe.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaCRUDCity {

    /**
     * Método principal que ejecuta la prueba de eliminación
     * de una ciudad y muestra los resultados en consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        CityController controller = new CityController();

        try {

            controller.eliminarCiudad(601);

            System.out.println("Ciudad eliminada correctamente.");

            City ciudad = controller.buscarCiudad(601);

            if (ciudad == null) {

                System.out.println("Verificación: la ciudad ya no existe.");

            } else {

                System.out.println("La ciudad todavía existe.");

            }

        } catch (SQLException e) {

            System.out.println("Error al eliminar: " + e.getMessage());

        }

    }

}

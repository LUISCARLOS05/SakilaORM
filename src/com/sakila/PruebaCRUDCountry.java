
package com.sakila;

import java.sql.SQLException;

import com.sakila.controllers.CountryController;
import com.sakila.models.Country;

/**
 * Clase de prueba encargada de verificar la operación
 * de eliminación de países en la base de datos Sakila.
 *
 * Utiliza CountryController para eliminar un país
 * y comprobar posteriormente si todavía existe.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaCRUDCountry {

    /**
     * Método principal que ejecuta la prueba de eliminación
     * de un país y muestra el resultado en la consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        CountryController controller = new CountryController();

        try {

            controller.eliminarPais(110);

            Country pais = controller.buscarPais(110);

            if (pais == null) {

                System.out.println("País eliminado correctamente.");

            } else {

                System.out.println("El país todavía existe.");

            }

        } catch (SQLException e) {

            System.out.println("Error al eliminar: " + e.getMessage());

        }

    }

}


package com.sakila;

import java.sql.SQLException;

import com.sakila.controllers.AddressController;
import com.sakila.models.Address;

/**
 * Clase de prueba encargada de verificar la operación
 * de eliminación de direcciones en la base de datos Sakila.
 *
 * Utiliza AddressController para eliminar una dirección
 * y comprobar si todavía existe mediante una consulta.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaCRUDAddress {

    /**
     * Método principal que ejecuta la prueba de eliminación
     * de una dirección y muestra los resultados en consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        AddressController controller = new AddressController();

        try {

            controller.eliminarDireccion(606);

            System.out.println("Dirección eliminada correctamente.");

            Address direccion = controller.buscarDireccion(606);

            if (direccion == null) {

                System.out.println("Verificación: la dirección ya no existe.");

            } else {

                System.out.println("La dirección todavía existe.");

            }

        } catch (SQLException e) {

            System.out.println("Error al eliminar: " + e.getMessage());

        }

    }

}

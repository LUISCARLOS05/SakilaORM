
package com.sakila;

import java.sql.SQLException;

import com.sakila.controllers.AddressController;
import com.sakila.models.Address;

/**
 * Clase de prueba encargada de consultar y mostrar
 * las direcciones registradas en la base de datos Sakila.
 *
 * Utiliza AddressController para obtener las direcciones
 * y mostrar sus identificadores, direcciones y ciudades.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaAddress {

    /**
     * Método principal que ejecuta la consulta de direcciones
     * y muestra los resultados en la consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        AddressController controlador = new AddressController();

        try {

            for (Address direccion : controlador.listarDirecciones()) {

                System.out.println(
                    direccion.getAddressId() + " - "
                    + direccion.getAddress() + " - "
                    + direccion.getCity().getCity()
                );

            }

            System.out.println("Consulta de direcciones completada.");

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }

    }

}


package com.sakila;

import java.sql.SQLException;

import com.sakila.controllers.CityController;
import com.sakila.models.City;

/**
 * Clase de prueba encargada de consultar y mostrar
 * las ciudades registradas en la base de datos Sakila.
 *
 * Utiliza CityController para obtener las ciudades
 * y presentar sus identificadores, nombres y países.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaCity {

    /**
     * Método principal que ejecuta la consulta de ciudades
     * y muestra los resultados en la consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        CityController controlador = new CityController();

        try {

            for (City ciudad : controlador.listarCiudades()) {

                System.out.println(
                    ciudad.getCityId() + " - "
                    + ciudad.getCity() + " - "
                    + ciudad.getCountry().getCountry()
                );

            }

            System.out.println("Consulta de ciudades completada.");

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }

    }

}

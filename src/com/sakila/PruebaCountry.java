
package com.sakila;

import java.sql.SQLException;

import com.sakila.controllers.CountryController;
import com.sakila.models.Country;

/**
 * Clase de prueba encargada de consultar y mostrar
 * los países registrados en la base de datos Sakila.
 *
 * Utiliza CountryController para obtener los países
 * y presentar sus identificadores y nombres.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaCountry {

    /**
     * Método principal que ejecuta la consulta de países
     * y muestra los resultados en la consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        CountryController controlador = new CountryController();

        try {

            for (Country pais : controlador.listarPaises()) {

                System.out.println(
                    pais.getCountryId() + " - " + pais.getCountry()
                );

            }

            System.out.println("Consulta de países completada.");

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }

    }

}


package com.sakila;

import java.sql.SQLException;

import com.sakila.controllers.LanguageController;
import com.sakila.models.Language;

/**
 * Clase de prueba encargada de consultar y mostrar
 * los idiomas registrados en la base de datos Sakila.
 *
 * Utiliza LanguageController para obtener los idiomas
 * y presentar sus identificadores y nombres.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaLanguage {

    /**
     * Método principal que ejecuta la consulta de idiomas
     * y muestra los resultados en la consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        LanguageController controlador = new LanguageController();

        try {

            for (Language idioma : controlador.listarIdiomas()) {

                System.out.println(
                    idioma.getLanguageId() + " - " + idioma.getName()
                );

            }

            System.out.println("Consulta de idiomas completada.");

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }

    }

}

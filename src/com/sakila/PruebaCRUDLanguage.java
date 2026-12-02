
package com.sakila;

import java.sql.SQLException;

import com.sakila.controllers.LanguageController;
import com.sakila.models.Language;

/**
 * Clase de prueba encargada de verificar la operación
 * de eliminación de idiomas en la base de datos Sakila.
 *
 * Utiliza LanguageController para eliminar un idioma
 * y comprobar posteriormente si todavía existe.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaCRUDLanguage {

    /**
     * Método principal que ejecuta la prueba de eliminación
     * de un idioma y muestra los resultados en consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        LanguageController controller = new LanguageController();

        try {

            controller.eliminarIdioma(7);

            System.out.println("Idioma eliminado correctamente.");

            Language idioma = controller.buscarIdioma(7);

            if (idioma == null) {

                System.out.println("Verificación: el idioma ya no existe.");

            } else {

                System.out.println("El idioma todavía existe.");

            }

        } catch (SQLException e) {

            System.out.println("Error al eliminar: " + e.getMessage());

        }

    }

}

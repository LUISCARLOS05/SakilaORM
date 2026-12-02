
package com.sakila;

import java.sql.SQLException;

import com.sakila.controllers.CategoryController;
import com.sakila.models.Category;

/**
 * Clase de prueba encargada de consultar y mostrar
 * las categorías registradas en la base de datos Sakila.
 *
 * Utiliza CategoryController para obtener las categorías
 * y presentar sus identificadores y nombres.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaCategory {

    /**
     * Método principal que ejecuta la consulta de categorías
     * y muestra los resultados en la consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        CategoryController controlador = new CategoryController();

        try {

            for (Category categoria : controlador.listarCategorias()) {

                System.out.println(
                    categoria.getCategoryId() + " - "
                    + categoria.getName()
                );

            }

            System.out.println("Consulta de categorías completada.");

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }

    }

}

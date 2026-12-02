
package com.sakila;

import java.sql.SQLException;
import java.util.List;

import com.sakila.controllers.FilmTextController;
import com.sakila.models.FilmText;

/**
 * Clase de prueba encargada de consultar y mostrar
 * los registros de texto de películas en la base de datos Sakila.
 *
 * Utiliza FilmTextController para obtener los registros
 * y presentar sus identificadores, títulos y descripciones.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaFilmText {

    /**
     * Método principal que ejecuta la consulta de registros
     * FilmText, muestra el total y presenta los primeros diez.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        FilmTextController controller = new FilmTextController();

        try {

            List<FilmText> peliculas = controller.listar();

            System.out.println("Total de registros FilmText: " + peliculas.size());

            for (int i = 0; i < Math.min(10, peliculas.size()); i++) {

                FilmText pelicula = peliculas.get(i);

                System.out.println(
                    "ID: " + pelicula.getFilmId()
                    + " | Pelicula: " + pelicula.getTitle()
                    + " | Descripcion: " + pelicula.getDescription()
                );

            }

        } catch (SQLException e) {

            System.out.println("Error al consultar FilmText: " + e.getMessage());

        }

    }

}

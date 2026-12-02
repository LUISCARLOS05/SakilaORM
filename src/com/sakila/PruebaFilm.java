
package com.sakila;

import java.sql.SQLException;
import java.util.List;

import com.sakila.controllers.FilmController;
import com.sakila.models.Film;

/**
 * Clase de prueba encargada de consultar y mostrar
 * las películas registradas en la base de datos Sakila.
 *
 * Utiliza FilmController para obtener la lista
 * de películas y presentar sus identificadores y títulos.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaFilm {

    /**
     * Método principal que ejecuta la consulta de películas,
     * muestra el total y presenta los primeros diez registros.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        FilmController controller = new FilmController();

        try {

            List<Film> peliculas = controller.listar();

            System.out.println("Total de películas: " + peliculas.size());

            for (int i = 0; i < Math.min(10, peliculas.size()); i++) {

                System.out.println(
                    peliculas.get(i).getFilmId() + " - " +
                    peliculas.get(i).getTitle()
                );

            }

        } catch (SQLException e) {

            System.out.println("Error al consultar películas: " + e.getMessage());

        }

    }

}

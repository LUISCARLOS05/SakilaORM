
package com.sakila;

import java.sql.SQLException;
import java.util.List;

import com.sakila.controllers.FilmActorController;
import com.sakila.models.FilmActor;

/**
 * Clase de prueba encargada de consultar y mostrar
 * las relaciones entre actores y películas en Sakila.
 *
 * Utiliza FilmActorController para obtener las relaciones
 * y presentar los datos principales de cada registro.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaFilmActor {

    /**
     * Método principal que ejecuta la consulta de relaciones
     * entre actores y películas, muestra el total y presenta
     * los primeros diez registros.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        FilmActorController controller = new FilmActorController();

        try {

            List<FilmActor> relaciones = controller.listar();

            System.out.println("Total de relaciones actor-pelicula: "
                    + relaciones.size());

            for (int i = 0; i < Math.min(10, relaciones.size()); i++) {

                FilmActor relacion = relaciones.get(i);

                System.out.println(
                    "Actor: " + relacion.getActor().getActorId()
                    + " | Nombre: " + relacion.getActor().getFirstName()
                    + " " + relacion.getActor().getLastName()
                    + " | Película: " + relacion.getFilm().getTitle()
                    + " | ID película: " + relacion.getFilm().getFilmId()
                );

            }

        } catch (SQLException e) {

            System.out.println("Error al consultar relaciones: "
                    + e.getMessage());

        }

    }

}

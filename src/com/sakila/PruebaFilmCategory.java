
package com.sakila;

import java.sql.SQLException;
import java.util.List;

import com.sakila.controllers.FilmCategoryController;
import com.sakila.models.FilmCategory;

/**
 * Clase de prueba encargada de consultar y mostrar
 * las relaciones entre categorías y películas en Sakila.
 *
 * Utiliza FilmCategoryController para obtener las relaciones
 * y presentar los datos principales de cada registro.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaFilmCategory {

    /**
     * Método principal que ejecuta la consulta de relaciones
     * entre categorías y películas, muestra el total y presenta
     * los primeros diez registros.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        FilmCategoryController controller = new FilmCategoryController();

        try {

            List<FilmCategory> relaciones = controller.listar();

            System.out.println("Total de relaciones categoria-pelicula: "
                    + relaciones.size());

            for (int i = 0; i < Math.min(10, relaciones.size()); i++) {

                FilmCategory relacion = relaciones.get(i);

                System.out.println(
                    "Categoria: " + relacion.getCategory().getCategoryId()
                    + " | Nombre: " + relacion.getCategory().getName()
                    + " | Pelicula: " + relacion.getFilm().getTitle()
                    + " | ID pelicula: " + relacion.getFilm().getFilmId()
                );

            }

        } catch (SQLException e) {

            System.out.println("Error al consultar relaciones: " + e.getMessage());

        }

    }

}

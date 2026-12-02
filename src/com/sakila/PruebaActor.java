
package com.sakila;

import java.sql.SQLException;
import java.util.List;

import com.sakila.controllers.ActorController;
import com.sakila.models.Actor;

/**
 * Clase de prueba encargada de consultar y mostrar
 * los actores registrados en la base de datos Sakila.
 *
 * Utiliza ActorController para obtener la lista de actores
 * y presentar sus identificadores y nombres.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaActor {

    /**
     * Método principal que ejecuta la consulta de actores
     * y muestra los resultados en la consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        ActorController controlador = new ActorController();

        try {

            List<Actor> actores = controlador.listarActores();

            System.out.println("LISTADO DE ACTORES DE SAKILA");
            System.out.println("-----------------------------");

            for (Actor actor : actores) {

                System.out.println(
                    actor.getActorId() + " - " +
                    actor.getFirstName() + " " +
                    actor.getLastName()
                );

            }

            System.out.println("-----------------------------");
            System.out.println("Total de actores: " + actores.size());

        } catch (SQLException e) {

            System.out.println("Error al consultar actores: " + e.getMessage());

        }

    }

}

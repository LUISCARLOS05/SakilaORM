
package com.sakila;

import java.sql.SQLException;

import com.sakila.controllers.ActorController;
import com.sakila.models.Actor;

/**
 * Clase de prueba encargada de verificar la operación
 * de eliminación de actores en la base de datos Sakila.
 *
 * Utiliza ActorController para eliminar un actor y comprobar
 * si todavía existe mediante una consulta posterior.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaCRUDActor {

    /**
     * Método principal que ejecuta la prueba de eliminación
     * y muestra el resultado en la consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        ActorController controller = new ActorController();

        try {

            controller.eliminarActor(201);

            Actor actor = controller.buscarActor(201);

            if (actor == null) {

                System.out.println("Actor eliminado correctamente.");

            } else {

                System.out.println("El actor todavía existe.");

            }

        } catch (SQLException e) {

            System.out.println("Error al eliminar: " + e.getMessage());

        }

    }

}

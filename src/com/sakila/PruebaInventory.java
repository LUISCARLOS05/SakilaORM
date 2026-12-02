
package com.sakila;

import java.sql.SQLException;
import java.util.List;

import com.sakila.controllers.InventoryController;
import com.sakila.models.Inventory;

/**
 * Clase de prueba encargada de consultar y mostrar
 * los registros de inventario de la base de datos Sakila.
 *
 * Utiliza InventoryController para obtener los inventarios
 * y presentar sus identificadores, películas y tiendas.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaInventory {

    /**
     * Método principal que ejecuta la consulta de inventario,
     * muestra el total y presenta los primeros diez registros.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        InventoryController controller = new InventoryController();

        try {

            List<Inventory> inventarios = controller.listar();

            System.out.println("Total de registros de inventario: " + inventarios.size());

            for (int i = 0; i < Math.min(10, inventarios.size()); i++) {

                Inventory inventario = inventarios.get(i);

                System.out.println(
                    "Inventario: " + inventario.getInventoryId() +
                    " | Película: " + inventario.getFilm().getTitle() +
                    " | Tienda: " + inventario.getStoreId()
                );

            }

        } catch (SQLException e) {

            System.out.println("Error al consultar inventario: " + e.getMessage());

        }

    }

}

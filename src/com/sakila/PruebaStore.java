
package com.sakila;

import java.sql.SQLException;
import java.util.List;

import com.sakila.controllers.StoreController;
import com.sakila.models.Store;

/**
 * Clase de prueba encargada de consultar y mostrar
 * las tiendas registradas en la base de datos Sakila.
 *
 * Utiliza StoreController para obtener las tiendas
 * y presentar sus gerentes y direcciones correspondientes.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaStore {

    /**
     * Método principal que ejecuta la consulta de tiendas
     * y muestra sus datos en la consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        StoreController controller = new StoreController();

        try {

            List<Store> tiendas = controller.listar();

            System.out.println("Total de tiendas: " + tiendas.size());

            for (int i = 0; i < tiendas.size(); i++) {

                Store tienda = tiendas.get(i);

                System.out.println(
                    "Tienda: " + tienda.getStoreId() +
                    " | Gerente: " + tienda.getManager().getFirstName() +
                    " " + tienda.getManager().getLastName() +
                    " | Dirección: " + tienda.getAddress().getAddress()
                );

            }

        } catch (SQLException e) {

            System.out.println("Error al consultar tiendas: " + e.getMessage());

        }

    }

}


package com.sakila;

import java.sql.Connection;
import com.sakila.data.Conexion;

/**
 * Clase de prueba encargada de verificar la conexión
 * entre la aplicación SakilaORM y la base de datos Sakila.
 *
 * Utiliza la clase Conexion para establecer la conexión
 * y comprobar si se realiza correctamente.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaConexion {

    /**
     * Método principal que ejecuta la prueba de conexión
     * y muestra el resultado en la consola.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        Connection conexion = Conexion.conectar();

        if (conexion != null) {

            System.out.println("Conexion exitosa con la base de datos Sakila.");

            try {

                conexion.close();

            } catch (Exception e) {

                System.out.println(e.getMessage());

            }

        } else {

            System.out.println("No se pudo conectar con Sakila.");

        }

    }

}

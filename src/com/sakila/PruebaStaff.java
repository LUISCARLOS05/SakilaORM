
package com.sakila;

import java.sql.SQLException;
import java.util.List;

import com.sakila.controllers.StaffController;
import com.sakila.models.Staff;

/**
 * Clase de prueba encargada de consultar y mostrar
 * los empleados registrados en la base de datos Sakila.
 *
 * Utiliza StaffController para obtener la lista
 * de empleados y presentar sus datos principales.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaStaff {

    /**
     * Método principal que ejecuta la consulta de empleados,
     * muestra el total y presenta los primeros diez registros.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        StaffController controller = new StaffController();

        try {

            List<Staff> empleados = controller.listar();

            System.out.println("Total de empleados: " + empleados.size());

            for (int i = 0; i < Math.min(10, empleados.size()); i++) {

                Staff empleado = empleados.get(i);

                System.out.println(
                    "Empleado: " + empleado.getStaffId() +
                    " | Nombre: " + empleado.getFirstName() +
                    " " + empleado.getLastName() +
                    " | Usuario: " + empleado.getUsername() +
                    " | Tienda: " + empleado.getStoreId()
                );

            }

        } catch (SQLException e) {

            System.out.println("Error al consultar empleados: " + e.getMessage());

        }

    }

}

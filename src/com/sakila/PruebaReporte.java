
package com.sakila;

import com.sakila.reports.ExportadorJSON;
import com.sakila.reports.ExportadorReportes;

/**
 * Clase de prueba encargada de verificar las funciones
 * de exportación de información de la base de datos Sakila.
 *
 * Utiliza ExportadorReportes para generar archivos CSV
 * y ExportadorJSON para generar archivos JSON.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class PruebaReporte {

    /**
     * Método principal que ejecuta las exportaciones
     * de todas las tablas en formatos CSV y JSON.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        ExportadorReportes csv = new ExportadorReportes();
        ExportadorJSON json = new ExportadorJSON();

        System.out.println("===== EXPORTACION CSV =====");
        csv.exportarTodasLasTablasCSV();

        System.out.println("\n===== EXPORTACION JSON =====");
        json.exportarTodasLasTablasJSON();

    }

}

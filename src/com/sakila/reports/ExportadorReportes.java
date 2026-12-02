
package com.sakila.reports;

import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

import com.sakila.data.Conexion;

/**
 * Clase encargada de exportar los registros de las tablas
 * de la base de datos Sakila a archivos en formato CSV.
 *
 * Los archivos generados se almacenan en la carpeta reportes_csv.
 *
 * @author
 * @version 1.0
 */
public class ExportadorReportes {

    /**
     * Exporta los registros de una tabla de la base de datos
     * a un archivo CSV.
     *
     * @param nombreTabla nombre de la tabla que se desea exportar.
     */
    public void exportarTablaCSV(String nombreTabla) {

        if (nombreTabla == null ||
            !nombreTabla.matches("[a-zA-Z_][a-zA-Z0-9_]*")) {

            System.out.println("Nombre de tabla no valido.");
            return;
        }

        Path carpeta = Paths.get("reportes_csv");

        try {
            Files.createDirectories(carpeta);

            String sql = "SELECT * FROM " + nombreTabla;

            try (Connection con = Conexion.conectar();
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                ResultSetMetaData meta = rs.getMetaData();
                int columnas = meta.getColumnCount();

                Path archivo = carpeta.resolve(nombreTabla + ".csv");

                try (BufferedWriter writer = Files.newBufferedWriter(
                        archivo, StandardCharsets.UTF_8)) {

                    writer.write('\uFEFF');

                    for (int i = 1; i <= columnas; i++) {
                        if (i > 1) {
                            writer.write(",");
                        }

                        writer.write(escaparCSV(meta.getColumnName(i)));
                    }

                    writer.newLine();

                    int filas = 0;

                    while (rs.next()) {

                        for (int i = 1; i <= columnas; i++) {
                            if (i > 1) {
                                writer.write(",");
                            }

                            Object valor = rs.getObject(i);

                            writer.write(escaparCSV(
                                valor == null ? "" : valor.toString()
                            ));
                        }

                        writer.newLine();
                        filas++;
                    }

                    System.out.println(
                        "CSV creado: " + archivo.toAbsolutePath()
                    );

                    System.out.println("Registros exportados: " + filas);
                }
            }

        } catch (Exception e) {
            System.out.println("Error al exportar CSV: " + e.getMessage());
        }
    }

    /**
     * Escapa los caracteres especiales de un valor para
     * almacenarlo correctamente en un archivo CSV.
     *
     * @param valor texto que se desea procesar.
     * @return texto encerrado entre comillas y con las comillas
     *         internas duplicadas.
     */
    private String escaparCSV(String valor) {

        return "\"" + valor.replace("\"", "\"\"") + "\"";
    }

    /**
     * Exporta todas las tablas principales de la base de datos
     * Sakila a archivos CSV individuales.
     */
    public void exportarTodasLasTablasCSV() {

        String[] tablas = {
            "actor",
            "address",
            "category",
            "city",
            "country",
            "customer",
            "film",
            "film_actor",
            "film_category",
            "film_text",
            "inventory",
            "language",
            "payment",
            "rental",
            "staff",
            "store"
        };

        System.out.println("===== EXPORTACION DE TABLAS CSV =====");

        for (String tabla : tablas) {

            System.out.println("\nExportando tabla: " + tabla);

            exportarTablaCSV(tabla);
        }

        System.out.println("\n===== EXPORTACION FINALIZADA =====");
    }
}

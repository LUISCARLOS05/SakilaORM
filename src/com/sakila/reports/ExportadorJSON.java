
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
 * de la base de datos Sakila a archivos en formato JSON.
 *
 * Los archivos generados se almacenan en la carpeta reportes_json.
 *
 * @author
 * @version 1.0
 */
public class ExportadorJSON {

    /**
     * Exporta todos los registros de una tabla de la base de datos
     * a un archivo JSON.
     *
     * @param nombreTabla nombre de la tabla que se desea exportar.
     */
    public void exportarTablaJSON(String nombreTabla) {

        if (nombreTabla == null ||
            !nombreTabla.matches("[a-zA-Z_][a-zA-Z0-9_]*")) {

            System.out.println("Nombre de tabla no valido.");
            return;
        }

        Path carpeta = Paths.get("reportes_json");

        try {
            Files.createDirectories(carpeta);

            String sql = "SELECT * FROM " + nombreTabla;

            try (Connection con = Conexion.conectar();
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                ResultSetMetaData meta = rs.getMetaData();
                int columnas = meta.getColumnCount();

                Path archivo = carpeta.resolve(nombreTabla + ".json");

                try (BufferedWriter writer = Files.newBufferedWriter(
                        archivo, StandardCharsets.UTF_8)) {

                    writer.write("[");
                    writer.newLine();

                    int filas = 0;

                    while (rs.next()) {

                        if (filas > 0) {
                            writer.write(",");
                            writer.newLine();
                        }

                        writer.write("  {");

                        for (int i = 1; i <= columnas; i++) {

                            if (i > 1) {
                                writer.write(",");
                            }

                            String nombre = meta.getColumnName(i);
                            Object valor = rs.getObject(i);

                            writer.newLine();
                            writer.write("    \"" + escaparJSON(nombre) + "\": ");

                            if (valor == null) {
                                writer.write("null");
                            } else if (valor instanceof Number ||
                                       valor instanceof Boolean) {
                                writer.write(valor.toString());
                            } else {
                                writer.write("\"" +
                                    escaparJSON(valor.toString()) + "\"");
                            }
                        }

                        writer.newLine();
                        writer.write("  }");

                        filas++;
                    }

                    writer.newLine();
                    writer.write("]");

                    System.out.println(
                        "JSON creado: " + archivo.toAbsolutePath()
                    );

                    System.out.println("Registros exportados: " + filas);
                }
            }

        } catch (Exception e) {
            System.out.println("Error al exportar JSON: " + e.getMessage());
        }
    }

    /**
     * Escapa los caracteres especiales de una cadena para
     * que pueda utilizarse correctamente en un archivo JSON.
     *
     * @param valor cadena de texto que se desea procesar.
     * @return cadena con los caracteres especiales escapados.
     */
    private String escaparJSON(String valor) {

        return valor
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\b", "\\b")
            .replace("\f", "\\f")
            .replace("\n", "\\n")
            .replace("\r", "\\r")
            .replace("\t", "\\t");
    }

    /**
     * Exporta todas las tablas principales de la base de datos
     * Sakila a archivos individuales en formato JSON.
     */
    public void exportarTodasLasTablasJSON() {

        String[] tablas = {
            "actor", "address", "category", "city", "country",
            "customer", "film", "film_actor", "film_category",
            "film_text", "inventory", "language", "payment",
            "rental", "staff", "store"
        };

        for (String tabla : tablas) {
            exportarTablaJSON(tabla);
        }
    }
}

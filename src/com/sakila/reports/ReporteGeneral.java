
package com.sakila.reports;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.sakila.data.Conexion;

/**
 * Genera reportes generales y estadísticas de la base de datos Sakila.
 *
 * Permite consultar totales, películas en inventario, actores,
 * alquileres, pagos y estadísticas organizadas por tienda,
 * cliente, ciudad y país.
 *
 * @author
 * @version 1.0
 */
public class ReporteGeneral {

    /**
     * Muestra la cantidad total de registros de las principales
     * tablas de la base de datos Sakila.
     */
    public void mostrarTotales() {

        String[] tablas = {
            "actor",
            "film",
            "customer",
            "staff",
            "store",
            "rental",
            "payment",
            "inventory"
        };

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement()) {

            System.out.println("===== REPORTES GENERALES SAKILA =====");

            for (String tabla : tablas) {

                String sql = "SELECT COUNT(*) FROM " + tabla;

                try (ResultSet rs = st.executeQuery(sql)) {

                    if (rs.next()) {
                        System.out.println(
                            "Total de " + tabla + ": " + rs.getInt(1)
                        );
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Error al generar reportes: " + e.getMessage());
        }
    }

    /**
     * Muestra las películas registradas en el inventario,
     * indicando cuántas unidades existen de cada una.
     */
    public void mostrarPeliculasInventario() {

        String sql = """
            SELECT f.film_id, f.title, COUNT(i.inventory_id) AS cantidad
            FROM film f
            INNER JOIN inventory i ON f.film_id = i.film_id
            GROUP BY f.film_id, f.title
            ORDER BY f.title
            """;

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("===== PELICULAS EN INVENTARIO =====");

            int total = 0;

            while (rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("film_id")
                    + " | Pelicula: " + rs.getString("title")
                    + " | Unidades: " + rs.getInt("cantidad")
                );

                total += rs.getInt("cantidad");
            }

            System.out.println("Total de unidades: " + total);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    /**
     * Muestra los actores registrados y las películas
     * en las que participa cada uno.
     */
    public void mostrarActoresYPeliculas() {

        String sql = """
            SELECT 
                a.actor_id,
                a.first_name,
                a.last_name,
                GROUP_CONCAT(f.title ORDER BY f.title SEPARATOR ', ') AS peliculas
            FROM actor a
            INNER JOIN film_actor fa ON a.actor_id = fa.actor_id
            INNER JOIN film f ON fa.film_id = f.film_id
            GROUP BY a.actor_id, a.first_name, a.last_name
            ORDER BY a.last_name, a.first_name
            """;

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("===== ACTORES Y SUS PELICULAS =====");

            int total = 0;

            while (rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("actor_id")
                    + " | Actor: " + rs.getString("first_name")
                    + " " + rs.getString("last_name")
                    + " | Peliculas: " + rs.getString("peliculas")
                );

                total++;
            }

            System.out.println("Total de actores: " + total);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Muestra la cantidad de alquileres realizados por cada cliente,
     * agrupados según la tienda donde fueron registrados.
     */
    public void mostrarAlquileresPorTiendaYCliente() {

        String sql = """
            SELECT
                s.store_id,
                c.customer_id,
                c.first_name,
                c.last_name,
                COUNT(r.rental_id) AS total_alquileres
            FROM rental r
            INNER JOIN customer c ON r.customer_id = c.customer_id
            INNER JOIN staff e ON r.staff_id = e.staff_id
            INNER JOIN store s ON e.store_id = s.store_id
            GROUP BY s.store_id, c.customer_id, c.first_name, c.last_name
            ORDER BY s.store_id, c.last_name, c.first_name
            """;

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("===== ALQUILERES POR TIENDA Y CLIENTE =====");

            int total = 0;

            while (rs.next()) {

                System.out.println(
                    "Tienda: " + rs.getInt("store_id")
                    + " | Cliente: " + rs.getString("first_name")
                    + " " + rs.getString("last_name")
                    + " | Alquileres: " + rs.getInt("total_alquileres")
                );

                total += rs.getInt("total_alquileres");
            }

            System.out.println("Total de alquileres registrados: " + total);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Muestra la cantidad de pagos y el importe cobrado
     * por cada cliente, agrupados por tienda.
     */
    public void mostrarPagosPorTiendaYCliente() {

        String sql = """
            SELECT
                s.store_id,
                c.customer_id,
                c.first_name,
                c.last_name,
                COUNT(p.payment_id) AS total_pagos,
                SUM(p.amount) AS total_cobrado
            FROM payment p
            INNER JOIN customer c ON p.customer_id = c.customer_id
            INNER JOIN staff e ON p.staff_id = e.staff_id
            INNER JOIN store s ON e.store_id = s.store_id
            GROUP BY s.store_id, c.customer_id, c.first_name, c.last_name
            ORDER BY s.store_id, c.last_name, c.first_name
            """;

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("===== PAGOS POR TIENDA Y CLIENTE =====");

            double totalCobrado = 0;

            while (rs.next()) {

                System.out.println(
                    "Tienda: " + rs.getInt("store_id")
                    + " | Cliente: " + rs.getString("first_name")
                    + " " + rs.getString("last_name")
                    + " | Pagos: " + rs.getInt("total_pagos")
                    + " | Total cobrado: $" + rs.getDouble("total_cobrado")
                );

                totalCobrado += rs.getDouble("total_cobrado");
            }

            System.out.printf("Total general cobrado: $%.2f%n", totalCobrado);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Presenta estadísticas generales de los pagos,
     * incluyendo el total cobrado, el promedio por pago
     * y los importes agrupados por tienda.
     */
    public void mostrarEstadisticasGenerales() {

        String sqlGeneral = """
            SELECT
                COUNT(payment_id) AS total_pagos,
                SUM(amount) AS total_cobrado,
                AVG(amount) AS promedio_pago
            FROM payment
            """;

        String sqlTiendas = """
            SELECT
                s.store_id,
                COUNT(p.payment_id) AS total_pagos,
                SUM(p.amount) AS total_cobrado
            FROM payment p
            INNER JOIN staff e ON p.staff_id = e.staff_id
            INNER JOIN store s ON e.store_id = s.store_id
            GROUP BY s.store_id
            ORDER BY s.store_id
            """;

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement()) {

            System.out.println("===== ESTADISTICAS GENERALES =====");

            try (ResultSet rs = st.executeQuery(sqlGeneral)) {

                if (rs.next()) {

                    System.out.println("Total de pagos: "
                        + rs.getInt("total_pagos"));

                    System.out.printf("Total cobrado: $%.2f%n",
                        rs.getDouble("total_cobrado"));

                    System.out.printf("Promedio por pago: $%.2f%n",
                        rs.getDouble("promedio_pago"));
                }
            }

            System.out.println("\n===== COBROS POR TIENDA =====");

            try (ResultSet rs = st.executeQuery(sqlTiendas)) {

                while (rs.next()) {

                    System.out.println(
                        "Tienda: " + rs.getInt("store_id")
                        + " | Pagos: " + rs.getInt("total_pagos")
                        + " | Total cobrado: $"
                        + String.format("%.2f", rs.getDouble("total_cobrado"))
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Clasifica los alquileres pendientes vencidos según
     * su antigüedad y calcula el importe estimado correspondiente.
     */
    public void mostrarAntiguedadAlquileresPendientes() {

        String sql = """
            SELECT
                CASE
                    WHEN DATEDIFF(CURDATE(),
                        DATE_ADD(r.rental_date,
                        INTERVAL f.rental_duration DAY)) BETWEEN 1 AND 30
                        THEN '1 a 30 dias'

                    WHEN DATEDIFF(CURDATE(),
                        DATE_ADD(r.rental_date,
                        INTERVAL f.rental_duration DAY)) BETWEEN 31 AND 60
                        THEN '31 a 60 dias'

                    WHEN DATEDIFF(CURDATE(),
                        DATE_ADD(r.rental_date,
                        INTERVAL f.rental_duration DAY)) BETWEEN 61 AND 90
                        THEN '61 a 90 dias'

                    ELSE 'Mas de 90 dias'
                END AS antiguedad,

                COUNT(r.rental_id) AS total_alquileres,
                SUM(f.rental_rate) AS importe_estimado

            FROM rental r
            INNER JOIN inventory i ON r.inventory_id = i.inventory_id
            INNER JOIN film f ON i.film_id = f.film_id

            WHERE r.return_date IS NULL
              AND DATE_ADD(r.rental_date,
                  INTERVAL f.rental_duration DAY) < CURDATE()

            GROUP BY antiguedad
            ORDER BY MIN(DATEDIFF(CURDATE(),
                DATE_ADD(r.rental_date,
                INTERVAL f.rental_duration DAY)))
            """;

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("===== ANTIGUEDAD DE ALQUILERES PENDIENTES =====");

            int total = 0;
            double importeTotal = 0;

            while (rs.next()) {

                System.out.println(
                    "Antiguedad: " + rs.getString("antiguedad")
                    + " | Alquileres: " + rs.getInt("total_alquileres")
                    + " | Importe estimado: $"
                    + String.format("%.2f", rs.getDouble("importe_estimado"))
                );

                total += rs.getInt("total_alquileres");
                importeTotal += rs.getDouble("importe_estimado");
            }

            System.out.println("Total de alquileres vencidos: " + total);
            System.out.printf("Importe estimado total: $%.2f%n", importeTotal);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Muestra la cantidad de alquileres registrados,
     * agrupados por tienda, ciudad y país.
     */
    public void mostrarAlquileresPorCiudadYPais() {

        String sql = """
            SELECT
                s.store_id,
                ci.city,
                co.country,
                COUNT(r.rental_id) AS total_alquileres
            FROM rental r
            INNER JOIN staff e ON r.staff_id = e.staff_id
            INNER JOIN store s ON e.store_id = s.store_id
            INNER JOIN address a ON s.address_id = a.address_id
            INNER JOIN city ci ON a.city_id = ci.city_id
            INNER JOIN country co ON ci.country_id = co.country_id
            GROUP BY s.store_id, ci.city, co.country
            ORDER BY co.country, ci.city, s.store_id
            """;

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("===== ALQUILERES POR CIUDAD Y PAIS =====");

            int total = 0;

            while (rs.next()) {

                System.out.println(
                    "Tienda: " + rs.getInt("store_id")
                    + " | Ciudad: " + rs.getString("city")
                    + " | Pais: " + rs.getString("country")
                    + " | Alquileres: " + rs.getInt("total_alquileres")
                );

                total += rs.getInt("total_alquileres");
            }

            System.out.println("Total de alquileres: " + total);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Muestra la cantidad de pagos y el importe cobrado,
     * agrupados por tienda, ciudad y país.
     */
    public void mostrarPagosPorCiudadYPais() {

        String sql = """
            SELECT
                s.store_id,
                ci.city,
                co.country,
                COUNT(p.payment_id) AS total_pagos,
                SUM(p.amount) AS total_cobrado
            FROM payment p
            INNER JOIN staff e ON p.staff_id = e.staff_id
            INNER JOIN store s ON e.store_id = s.store_id
            INNER JOIN address a ON s.address_id = a.address_id
            INNER JOIN city ci ON a.city_id = ci.city_id
            INNER JOIN country co ON ci.country_id = co.country_id
            GROUP BY s.store_id, ci.city, co.country
            ORDER BY s.store_id
            """;

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("===== PAGOS POR CIUDAD Y PAIS =====");

            double totalGeneral = 0;

            while (rs.next()) {

                System.out.println(
                    "Tienda: " + rs.getInt("store_id")
                    + " | Ciudad: " + rs.getString("city")
                    + " | Pais: " + rs.getString("country")
                    + " | Pagos: " + rs.getInt("total_pagos")
                    + " | Total cobrado: $"
                    + String.format("%.2f", rs.getDouble("total_cobrado"))
                );

                totalGeneral += rs.getDouble("total_cobrado");
            }

            System.out.printf("Total general cobrado: $%.2f%n", totalGeneral);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Customer;
import com.sakila.models.Film;
import com.sakila.models.Inventory;
import com.sakila.models.Rental;

public final class RentalDataContext extends DataContext<Rental> {

    private static final String CONSULTA =
        "SELECT r.*, i.store_id, i.film_id, f.title, " +
        "c.first_name, c.last_name " +
        "FROM rental r " +
        "JOIN inventory i ON r.inventory_id = i.inventory_id " +
        "JOIN film f ON i.film_id = f.film_id " +
        "JOIN customer c ON r.customer_id = c.customer_id ";

    @Override
    protected void ejecutarPost(Rental alquiler) throws SQLException {

        String sql = "INSERT INTO rental " +
            "(rental_date, inventory_id, customer_id, return_date, staff_id) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            prepararDatos(ps, alquiler);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    alquiler.setRentalId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    protected Rental ejecutarGet(Object id) throws SQLException {

        String sql = CONSULTA + "WHERE r.rental_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setObject(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirAlquiler(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<Rental> ejecutarGetTodos() throws SQLException {

        List<Rental> alquileres = new ArrayList<>();
        String sql = CONSULTA + "ORDER BY r.rental_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                alquileres.add(convertirAlquiler(rs));
            }
        }

        return alquileres;
    }

    @Override
    protected void ejecutarPut(Rental alquiler) throws SQLException {

        String sql = "UPDATE rental SET rental_date=?, inventory_id=?, " +
            "customer_id=?, return_date=?, staff_id=? WHERE rental_id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            prepararDatos(ps, alquiler);
            ps.setInt(6, alquiler.getRentalId());
            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {

        String sql = "DELETE FROM rental WHERE rental_id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setObject(1, id);
            ps.executeUpdate();
        }
    }

    private void prepararDatos(PreparedStatement ps, Rental alquiler)
            throws SQLException {

        if (alquiler.getRentalDate() == null ||
            alquiler.getInventory() == null ||
            alquiler.getCustomer() == null) {
            throw new SQLException("El alquiler necesita fecha, inventario y cliente.");
        }

        ps.setTimestamp(1, Timestamp.valueOf(alquiler.getRentalDate()));
        ps.setInt(2, alquiler.getInventory().getInventoryId());
        ps.setInt(3, alquiler.getCustomer().getCustomerId());

        if (alquiler.getReturnDate() == null) {
            ps.setNull(4, java.sql.Types.TIMESTAMP);
        } else {
            ps.setTimestamp(4, Timestamp.valueOf(alquiler.getReturnDate()));
        }

        ps.setInt(5, alquiler.getStaffId());
    }

    private Rental convertirAlquiler(ResultSet rs) throws SQLException {

        Rental alquiler = new Rental();

        alquiler.setRentalId(rs.getInt("rental_id"));

        Timestamp fechaAlquiler = rs.getTimestamp("rental_date");
        if (fechaAlquiler != null) {
            alquiler.setRentalDate(fechaAlquiler.toLocalDateTime());
        }

        Timestamp fechaDevolucion = rs.getTimestamp("return_date");
        if (fechaDevolucion != null) {
            alquiler.setReturnDate(fechaDevolucion.toLocalDateTime());
        }

        Timestamp actualizacion = rs.getTimestamp("last_update");
        if (actualizacion != null) {
            alquiler.setLastUpdate(actualizacion.toLocalDateTime());
        }

        alquiler.setStaffId(rs.getInt("staff_id"));

        Inventory inventario = new Inventory();
        inventario.setInventoryId(rs.getInt("inventory_id"));
        inventario.setStoreId(rs.getInt("store_id"));

        Film film = new Film();
        film.setFilmId(rs.getInt("film_id"));
        film.setTitle(rs.getString("title"));

        inventario.setFilm(film);
        alquiler.setInventory(inventario);

        Customer cliente = new Customer();
        cliente.setCustomerId(rs.getInt("customer_id"));
        cliente.setFirstName(rs.getString("first_name"));
        cliente.setLastName(rs.getString("last_name"));

        alquiler.setCustomer(cliente);

        return alquiler;
    }
}

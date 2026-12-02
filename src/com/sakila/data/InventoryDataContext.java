
package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Film;
import com.sakila.models.Inventory;

public final class InventoryDataContext extends DataContext<Inventory> {

    private static final String CONSULTA =
        "SELECT i.inventory_id, i.store_id, f.film_id, f.title " +
        "FROM inventory i " +
        "JOIN film f ON i.film_id = f.film_id ";

    @Override
    protected void ejecutarPost(Inventory inventario) throws SQLException {

        String sql = "INSERT INTO inventory (film_id, store_id) VALUES (?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, inventario.getFilm().getFilmId());
            ps.setInt(2, inventario.getStoreId());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    inventario.setInventoryId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    protected Inventory ejecutarGet(Object id) throws SQLException {

        String sql = CONSULTA + "WHERE i.inventory_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setObject(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirInventario(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<Inventory> ejecutarGetTodos() throws SQLException {

        List<Inventory> inventarios = new ArrayList<>();
        String sql = CONSULTA + "ORDER BY i.inventory_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                inventarios.add(convertirInventario(rs));
            }
        }

        return inventarios;
    }

    @Override
    protected void ejecutarPut(Inventory inventario) throws SQLException {

        String sql = "UPDATE inventory SET film_id=?, store_id=? WHERE inventory_id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, inventario.getFilm().getFilmId());
            ps.setInt(2, inventario.getStoreId());
            ps.setInt(3, inventario.getInventoryId());
            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {

        String sql = "DELETE FROM inventory WHERE inventory_id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setObject(1, id);
            ps.executeUpdate();
        }
    }

    private Inventory convertirInventario(ResultSet rs) throws SQLException {

        Inventory inventario = new Inventory();

        inventario.setInventoryId(rs.getInt("inventory_id"));
        inventario.setStoreId(rs.getInt("store_id"));

        Film film = new Film();
        film.setFilmId(rs.getInt("film_id"));
        film.setTitle(rs.getString("title"));

        inventario.setFilm(film);

        return inventario;
    }
}

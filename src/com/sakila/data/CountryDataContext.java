
package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Country;

public final class CountryDataContext extends DataContext<Country> {

    @Override
    protected void ejecutarPost(Country objeto) throws SQLException {
        String sql = "INSERT INTO country (country) VALUES (?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, objeto.getCountry());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    objeto.setCountryId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    protected Country ejecutarGet(Object id) throws SQLException {
        String sql = "SELECT * FROM country WHERE country_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirCountry(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<Country> ejecutarGetTodos() throws SQLException {
        List<Country> lista = new ArrayList<>();
        String sql = "SELECT * FROM country ORDER BY country_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirCountry(rs));
            }
        }

        return lista;
    }

    @Override
    protected void ejecutarPut(Country objeto) throws SQLException {
        String sql = "UPDATE country SET country = ? WHERE country_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, objeto.getCountry());
            ps.setInt(2, objeto.getCountryId());
            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {
        String sql = "DELETE FROM country WHERE country_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());
            ps.executeUpdate();
        }
    }

    private Country convertirCountry(ResultSet rs) throws SQLException {
        return new Country(
                rs.getInt("country_id"),
                rs.getString("country"),
                rs.getTimestamp("last_update").toLocalDateTime()
        );
    }
}

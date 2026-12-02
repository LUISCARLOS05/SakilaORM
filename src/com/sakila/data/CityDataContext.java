
package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.City;
import com.sakila.models.Country;

public final class CityDataContext extends DataContext<City> {

    @Override
    protected void ejecutarPost(City objeto) throws SQLException {
        String sql = "INSERT INTO city (city, country_id) VALUES (?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, objeto.getCity());
            ps.setInt(2, objeto.getCountry().getCountryId());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    objeto.setCityId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    protected City ejecutarGet(Object id) throws SQLException {
        String sql = "SELECT c.city_id, c.city, c.last_update, "
                   + "co.country_id, co.country, co.last_update AS country_update "
                   + "FROM city c JOIN country co "
                   + "ON c.country_id = co.country_id "
                   + "WHERE c.city_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirCity(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<City> ejecutarGetTodos() throws SQLException {
        List<City> lista = new ArrayList<>();

        String sql = "SELECT c.city_id, c.city, c.last_update, "
                   + "co.country_id, co.country, co.last_update AS country_update "
                   + "FROM city c JOIN country co "
                   + "ON c.country_id = co.country_id "
                   + "ORDER BY c.city_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirCity(rs));
            }
        }

        return lista;
    }

    @Override
    protected void ejecutarPut(City objeto) throws SQLException {
        String sql = "UPDATE city SET city = ?, country_id = ? "
                   + "WHERE city_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, objeto.getCity());
            ps.setInt(2, objeto.getCountry().getCountryId());
            ps.setInt(3, objeto.getCityId());
            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {
        String sql = "DELETE FROM city WHERE city_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());
            ps.executeUpdate();
        }
    }

    private City convertirCity(ResultSet rs) throws SQLException {
        Country pais = new Country(
                rs.getInt("country_id"),
                rs.getString("country"),
                rs.getTimestamp("country_update").toLocalDateTime()
        );

        return new City(
                rs.getInt("city_id"),
                rs.getString("city"),
                pais,
                rs.getTimestamp("last_update").toLocalDateTime()
        );
    }
}

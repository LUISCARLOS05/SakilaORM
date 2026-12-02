
package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Address;
import com.sakila.models.City;

public final class AddressDataContext extends DataContext<Address> {

    @Override
    protected void ejecutarPost(Address objeto) throws SQLException {
        String sql = "INSERT INTO address "
                + "(address, address2, district, city_id, postal_code, phone, location) "
                + "VALUES (?, ?, ?, ?, ?, ?, ST_GeomFromText(?))";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, objeto.getAddress());
            ps.setString(2, objeto.getAddress2());
            ps.setString(3, objeto.getDistrict());
            ps.setInt(4, objeto.getCity().getCityId());
            ps.setString(5, objeto.getPostalCode());
            ps.setString(6, objeto.getPhone());
            ps.setString(7, "POINT(0 0)");

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    objeto.setAddressId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    protected Address ejecutarGet(Object id) throws SQLException {
        String sql = "SELECT a.*, c.city_id, c.city "
                + "FROM address a JOIN city c ON a.city_id = c.city_id "
                + "WHERE a.address_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirAddress(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<Address> ejecutarGetTodos() throws SQLException {
        List<Address> lista = new ArrayList<>();

        String sql = "SELECT a.*, c.city_id, c.city "
                + "FROM address a JOIN city c ON a.city_id = c.city_id "
                + "ORDER BY a.address_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirAddress(rs));
            }
        }

        return lista;
    }

    @Override
    protected void ejecutarPut(Address objeto) throws SQLException {
        String sql = "UPDATE address SET address = ?, address2 = ?, "
                + "district = ?, city_id = ?, postal_code = ?, phone = ? "
                + "WHERE address_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, objeto.getAddress());
            ps.setString(2, objeto.getAddress2());
            ps.setString(3, objeto.getDistrict());
            ps.setInt(4, objeto.getCity().getCityId());
            ps.setString(5, objeto.getPostalCode());
            ps.setString(6, objeto.getPhone());
            ps.setInt(7, objeto.getAddressId());

            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {
        String sql = "DELETE FROM address WHERE address_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());
            ps.executeUpdate();
        }
    }

    private Address convertirAddress(ResultSet rs) throws SQLException {
        City ciudad = new City();
        ciudad.setCityId(rs.getInt("city_id"));
        ciudad.setCity(rs.getString("city"));

        Address direccion = new Address();
        direccion.setAddressId(rs.getInt("address_id"));
        direccion.setAddress(rs.getString("address"));
        direccion.setAddress2(rs.getString("address2"));
        direccion.setDistrict(rs.getString("district"));
        direccion.setCity(ciudad);
        direccion.setPostalCode(rs.getString("postal_code"));
        direccion.setPhone(rs.getString("phone"));
        direccion.setLocation(rs.getString("location"));
        direccion.setLastUpdate(
                rs.getTimestamp("last_update").toLocalDateTime()
        );

        return direccion;
    }
}

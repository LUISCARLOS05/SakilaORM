
package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Address;
import com.sakila.models.Staff;

public final class StaffDataContext extends DataContext<Staff> {

    @Override
    protected void ejecutarPost(Staff empleado) throws SQLException {

        String sql = "INSERT INTO staff "
                + "(first_name, last_name, address_id, picture, email, "
                + "store_id, active, username, password) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            prepararDatos(ps, empleado);
            ps.executeUpdate();
        }
    }

    @Override
    protected Staff ejecutarGet(Object id) throws SQLException {

        String sql = consultarBase() + " WHERE s.staff_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirStaff(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<Staff> ejecutarGetTodos() throws SQLException {

        List<Staff> empleados = new ArrayList<>();
        String sql = consultarBase() + " ORDER BY s.staff_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                empleados.add(convertirStaff(rs));
            }
        }

        return empleados;
    }

    @Override
    protected void ejecutarPut(Staff empleado) throws SQLException {

        String sql = "UPDATE staff SET first_name = ?, last_name = ?, "
                + "address_id = ?, picture = ?, email = ?, store_id = ?, "
                + "active = ?, username = ?, password = ? "
                + "WHERE staff_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            prepararDatos(ps, empleado);
            ps.setInt(10, empleado.getStaffId());
            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {

        String sql = "UPDATE staff SET active = false WHERE staff_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());
            ps.executeUpdate();
        }
    }

    private String consultarBase() {

        return "SELECT s.staff_id, s.first_name, s.last_name, "
                + "s.address_id, s.picture, s.email, s.store_id, "
                + "s.active, s.username, s.password, s.last_update, "
                + "a.address, a.district "
                + "FROM staff s "
                + "INNER JOIN address a ON s.address_id = a.address_id";
    }

    private void prepararDatos(PreparedStatement ps, Staff empleado)
            throws SQLException {

        if (empleado.getAddress() == null) {
            throw new SQLException("El empleado debe tener una dirección.");
        }

        ps.setString(1, empleado.getFirstName());
        ps.setString(2, empleado.getLastName());
        ps.setInt(3, empleado.getAddress().getAddressId());

        if (empleado.getPicture() == null) {
            ps.setNull(4, Types.BLOB);
        } else {
            ps.setBytes(4, empleado.getPicture());
        }

        ps.setString(5, empleado.getEmail());
        ps.setInt(6, empleado.getStoreId());
        ps.setBoolean(7, empleado.isActive());
        ps.setString(8, empleado.getUsername());
        ps.setString(9, empleado.getPassword());
    }

    private Staff convertirStaff(ResultSet rs) throws SQLException {

        Staff empleado = new Staff();

        empleado.setStaffId(rs.getInt("staff_id"));
        empleado.setFirstName(rs.getString("first_name"));
        empleado.setLastName(rs.getString("last_name"));
        empleado.setEmail(rs.getString("email"));
        empleado.setStoreId(rs.getInt("store_id"));
        empleado.setActive(rs.getBoolean("active"));
        empleado.setUsername(rs.getString("username"));
        empleado.setPassword(rs.getString("password"));

        byte[] imagen = rs.getBytes("picture");
        empleado.setPicture(imagen);

        Timestamp fecha = rs.getTimestamp("last_update");

        if (fecha != null) {
            empleado.setLastUpdate(fecha.toLocalDateTime());
        }

        Address direccion = new Address();
        direccion.setAddressId(rs.getInt("address_id"));
        direccion.setAddress(rs.getString("address"));
        direccion.setDistrict(rs.getString("district"));

        empleado.setAddress(direccion);

        return empleado;
    }
}


package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Address;
import com.sakila.models.Customer;

public final class CustomerDataContext extends DataContext<Customer> {

    private static final String CONSULTA =
        "SELECT c.*, a.address, a.address2, a.district, a.city_id, " +
        "a.postal_code, a.phone " +
        "FROM customer c " +
        "JOIN address a ON c.address_id = a.address_id ";

    @Override
    protected void ejecutarPost(Customer cliente) throws SQLException {

        String sql = "INSERT INTO customer " +
            "(store_id, first_name, last_name, email, address_id, active, create_date) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            prepararDatos(ps, cliente);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    cliente.setCustomerId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    protected Customer ejecutarGet(Object id) throws SQLException {

        String sql = CONSULTA + "WHERE c.customer_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setObject(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirCliente(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<Customer> ejecutarGetTodos() throws SQLException {

        List<Customer> clientes = new ArrayList<>();
        String sql = CONSULTA + "ORDER BY c.customer_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                clientes.add(convertirCliente(rs));
            }
        }

        return clientes;
    }

    @Override
    protected void ejecutarPut(Customer cliente) throws SQLException {

        String sql = "UPDATE customer SET store_id=?, first_name=?, last_name=?, " +
            "email=?, address_id=?, active=? WHERE customer_id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            prepararDatos(ps, cliente);
            ps.setInt(7, cliente.getCustomerId());
            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {

        String sql = "UPDATE customer SET active = false WHERE customer_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setObject(1, id);
            ps.executeUpdate();
        }
    }

    private void prepararDatos(PreparedStatement ps, Customer cliente)
            throws SQLException {

        if (cliente.getAddress() == null) {
            throw new SQLException("El cliente debe tener una dirección.");
        }

        ps.setInt(1, cliente.getStoreId());
        ps.setString(2, cliente.getFirstName());
        ps.setString(3, cliente.getLastName());
        ps.setString(4, cliente.getEmail());
        ps.setInt(5, cliente.getAddress().getAddressId());
        ps.setBoolean(6, cliente.isActive());

        if (cliente.getCreateDate() == null) {
            ps.setTimestamp(7, new java.sql.Timestamp(System.currentTimeMillis()));
        } else {
            ps.setTimestamp(7, java.sql.Timestamp.valueOf(cliente.getCreateDate()));
        }
    }

    private Customer convertirCliente(ResultSet rs) throws SQLException {

        Customer cliente = new Customer();

        cliente.setCustomerId(rs.getInt("customer_id"));
        cliente.setStoreId(rs.getInt("store_id"));
        cliente.setFirstName(rs.getString("first_name"));
        cliente.setLastName(rs.getString("last_name"));
        cliente.setEmail(rs.getString("email"));
        cliente.setActive(rs.getBoolean("active"));

        java.sql.Timestamp fechaCreacion = rs.getTimestamp("create_date");
        if (fechaCreacion != null) {
            cliente.setCreateDate(fechaCreacion.toLocalDateTime());
        }

        java.sql.Timestamp actualizacion = rs.getTimestamp("last_update");
        if (actualizacion != null) {
            cliente.setLastUpdate(actualizacion.toLocalDateTime());
        }

        Address direccion = new Address();
        direccion.setAddressId(rs.getInt("address_id"));
        direccion.setAddress(rs.getString("address"));
        direccion.setAddress2(rs.getString("address2"));
        direccion.setDistrict(rs.getString("district"));
        direccion.setPostalCode(rs.getString("postal_code"));
        direccion.setPhone(rs.getString("phone"));

        cliente.setAddress(direccion);

        return cliente;
    }
}

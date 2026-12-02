
package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.sql.Timestamp;

import com.sakila.models.Customer;
import com.sakila.models.Payment;
import com.sakila.models.Rental;
import java.time.LocalDateTime;

public final class PaymentDataContext extends DataContext<Payment> {

    @Override
    protected void ejecutarPost(Payment pago) throws SQLException {

        String sql = "INSERT INTO payment "
                + "(customer_id, staff_id, rental_id, amount, payment_date) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            prepararDatos(ps, pago);
            ps.executeUpdate();
        }
    }

    @Override
    protected Payment ejecutarGet(Object id) throws SQLException {

        String sql = consultarBase() + " WHERE p.payment_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, (Integer) id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirPago(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<Payment> ejecutarGetTodos() throws SQLException {

        List<Payment> pagos = new ArrayList<>();

        String sql = consultarBase() + " ORDER BY p.payment_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                pagos.add(convertirPago(rs));
            }
        }

        return pagos;
    }

    @Override
    protected void ejecutarPut(Payment pago) throws SQLException {

        String sql = "UPDATE payment SET customer_id = ?, "
                + "staff_id = ?, rental_id = ?, amount = ?, "
                + "payment_date = ? WHERE payment_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            prepararDatos(ps, pago);
            ps.setInt(6, pago.getPaymentId());

            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {

        String sql = "DELETE FROM payment WHERE payment_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, (Integer) id);
            ps.executeUpdate();
        }
    }

    private String consultarBase() {

        return "SELECT p.payment_id, p.customer_id, p.staff_id, "
                + "p.rental_id, p.amount, p.payment_date, p.last_update, "
                + "c.first_name, c.last_name "
                + "FROM payment p "
                + "INNER JOIN customer c "
                + "ON p.customer_id = c.customer_id";
    }

    private void prepararDatos(PreparedStatement ps, Payment pago)
            throws SQLException {

        if (pago.getCustomer() == null) {
            throw new SQLException("El pago debe tener un cliente.");
        }

        if (pago.getAmount() == null || pago.getPaymentDate() == null) {
            throw new SQLException(
                    "El monto y la fecha del pago son obligatorios.");
        }

        ps.setInt(1, pago.getCustomer().getCustomerId());
        ps.setInt(2, pago.getStaffId());

        if (pago.getRental() == null) {
            ps.setNull(3, Types.INTEGER);
        } else {
            ps.setInt(3, pago.getRental().getRentalId());
        }

        ps.setBigDecimal(4, pago.getAmount());
        ps.setTimestamp(5, Timestamp.valueOf(pago.getPaymentDate()));
    }

    private Payment convertirPago(ResultSet rs) throws SQLException {

        Payment pago = new Payment();

        pago.setPaymentId(rs.getInt("payment_id"));

        Customer cliente = new Customer();
        cliente.setCustomerId(rs.getInt("customer_id"));
        cliente.setFirstName(rs.getString("first_name"));
        cliente.setLastName(rs.getString("last_name"));

        pago.setCustomer(cliente);
        pago.setStaffId(rs.getInt("staff_id"));

        int rentalId = rs.getInt("rental_id");

        if (!rs.wasNull()) {
            Rental alquiler = new Rental();
            alquiler.setRentalId(rentalId);
            pago.setRental(alquiler);
        }

        pago.setAmount(rs.getBigDecimal("amount"));
        pago.setPaymentDate(rs.getObject("payment_date", LocalDateTime.class));
        pago.setLastUpdate(rs.getObject("last_update", LocalDateTime.class));

        return pago;
    }
}

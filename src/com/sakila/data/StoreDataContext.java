
package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Address;
import com.sakila.models.Staff;
import com.sakila.models.Store;

public final class StoreDataContext extends DataContext<Store> {

    @Override
    protected void ejecutarPost(Store tienda) throws SQLException {

        String sql = "INSERT INTO store (manager_staff_id, address_id) "
                + "VALUES (?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            prepararDatos(ps, tienda);
            ps.executeUpdate();
        }
    }

    @Override
    protected Store ejecutarGet(Object id) throws SQLException {

        String sql = consultarBase() + " WHERE s.store_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, (Integer) id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirTienda(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<Store> ejecutarGetTodos() throws SQLException {

        List<Store> tiendas = new ArrayList<>();
        String sql = consultarBase() + " ORDER BY s.store_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                tiendas.add(convertirTienda(rs));
            }
        }

        return tiendas;
    }

    @Override
    protected void ejecutarPut(Store tienda) throws SQLException {

        String sql = "UPDATE store SET manager_staff_id = ?, "
                + "address_id = ? WHERE store_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            prepararDatos(ps, tienda);
            ps.setInt(3, tienda.getStoreId());
            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {

        String sql = "DELETE FROM store WHERE store_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, (Integer) id);
            ps.executeUpdate();
        }
    }

    private String consultarBase() {

        return "SELECT s.store_id, s.manager_staff_id, s.address_id, "
                + "s.last_update, st.first_name, st.last_name, "
                + "a.address, a.district "
                + "FROM store s "
                + "INNER JOIN staff st "
                + "ON s.manager_staff_id = st.staff_id "
                + "INNER JOIN address a "
                + "ON s.address_id = a.address_id";
    }

    private void prepararDatos(PreparedStatement ps, Store tienda)
            throws SQLException {

        if (tienda.getManager() == null || tienda.getAddress() == null) {
            throw new SQLException(
                    "La tienda debe tener un gerente y una dirección.");
        }

        ps.setInt(1, tienda.getManager().getStaffId());
        ps.setInt(2, tienda.getAddress().getAddressId());
    }

    private Store convertirTienda(ResultSet rs) throws SQLException {

        Store tienda = new Store();

        tienda.setStoreId(rs.getInt("store_id"));

        Staff gerente = new Staff();
        gerente.setStaffId(rs.getInt("manager_staff_id"));
        gerente.setFirstName(rs.getString("first_name"));
        gerente.setLastName(rs.getString("last_name"));

        tienda.setManager(gerente);

        Address direccion = new Address();
        direccion.setAddressId(rs.getInt("address_id"));
        direccion.setAddress(rs.getString("address"));
        direccion.setDistrict(rs.getString("district"));

        tienda.setAddress(direccion);

        Timestamp fecha = rs.getTimestamp("last_update");

        if (fecha != null) {
            tienda.setLastUpdate(fecha.toLocalDateTime());
        }

        return tienda;
    }
}

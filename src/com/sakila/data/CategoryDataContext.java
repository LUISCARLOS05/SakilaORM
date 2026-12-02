
package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Category;

public final class CategoryDataContext extends DataContext<Category> {

    @Override
    protected void ejecutarPost(Category objeto) throws SQLException {
        String sql = "INSERT INTO category (name) VALUES (?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, objeto.getName());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    objeto.setCategoryId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    protected Category ejecutarGet(Object id) throws SQLException {
        String sql = "SELECT * FROM category WHERE category_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirCategory(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<Category> ejecutarGetTodos() throws SQLException {
        List<Category> lista = new ArrayList<>();
        String sql = "SELECT * FROM category ORDER BY category_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirCategory(rs));
            }
        }

        return lista;
    }

    @Override
    protected void ejecutarPut(Category objeto) throws SQLException {
        String sql = "UPDATE category SET name = ? WHERE category_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, objeto.getName());
            ps.setInt(2, objeto.getCategoryId());
            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {
        String sql = "DELETE FROM category WHERE category_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());
            ps.executeUpdate();
        }
    }

    private Category convertirCategory(ResultSet rs) throws SQLException {
        return new Category(
                rs.getInt("category_id"),
                rs.getString("name"),
                rs.getTimestamp("last_update").toLocalDateTime()
        );
    }
}

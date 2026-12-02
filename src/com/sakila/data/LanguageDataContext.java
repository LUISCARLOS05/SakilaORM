
package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Language;

public final class LanguageDataContext extends DataContext<Language> {

    @Override
    protected void ejecutarPost(Language objeto) throws SQLException {
        String sql = "INSERT INTO language (name) VALUES (?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, objeto.getName());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    objeto.setLanguageId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    protected Language ejecutarGet(Object id) throws SQLException {
        String sql = "SELECT * FROM language WHERE language_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirLanguage(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<Language> ejecutarGetTodos() throws SQLException {
        List<Language> lista = new ArrayList<>();
        String sql = "SELECT * FROM language ORDER BY language_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirLanguage(rs));
            }
        }

        return lista;
    }

    @Override
    protected void ejecutarPut(Language objeto) throws SQLException {
        String sql = "UPDATE language SET name = ? WHERE language_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, objeto.getName());
            ps.setInt(2, objeto.getLanguageId());
            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {
        String sql = "DELETE FROM language WHERE language_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());
            ps.executeUpdate();
        }
    }

    private Language convertirLanguage(ResultSet rs) throws SQLException {
        return new Language(
                rs.getInt("language_id"),
                rs.getString("name"),
                rs.getTimestamp("last_update").toLocalDateTime()
        );
    }
}

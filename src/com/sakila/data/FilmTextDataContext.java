package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.FilmText;

public final class FilmTextDataContext extends DataContext<FilmText> {

    @Override
    protected void ejecutarPost(FilmText filmText) throws SQLException {
        String sql = "INSERT INTO film_text (film_id, title, description) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, filmText.getFilmId());
            ps.setString(2, filmText.getTitle());
            ps.setString(3, filmText.getDescription());

            ps.executeUpdate();
        }
    }

    @Override
    protected FilmText ejecutarGet(Object id) throws SQLException {
        String sql = "SELECT film_id, title, description "
                   + "FROM film_text WHERE film_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, (Integer) id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirFilmText(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<FilmText> ejecutarGetTodos() throws SQLException {
        List<FilmText> lista = new ArrayList<>();

        String sql = "SELECT film_id, title, description "
                   + "FROM film_text ORDER BY film_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirFilmText(rs));
            }
        }

        return lista;
    }

    @Override
    protected void ejecutarPut(FilmText filmText) throws SQLException {
        String sql = "UPDATE film_text SET title = ?, description = ? "
                   + "WHERE film_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, filmText.getTitle());
            ps.setString(2, filmText.getDescription());
            ps.setInt(3, filmText.getFilmId());

            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {
        String sql = "DELETE FROM film_text WHERE film_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, (Integer) id);
            ps.executeUpdate();
        }
    }

    private FilmText convertirFilmText(ResultSet rs) throws SQLException {
        FilmText filmText = new FilmText();

        filmText.setFilmId(rs.getInt("film_id"));
        filmText.setTitle(rs.getString("title"));
        filmText.setDescription(rs.getString("description"));

        return filmText;
    }
}
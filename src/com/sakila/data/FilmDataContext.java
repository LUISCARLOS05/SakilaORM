
package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Film;
import com.sakila.models.Entity;
import com.sakila.models.Language;

public final class FilmDataContext extends DataContext<Film> {

    private static final String CONSULTA =
            "SELECT f.*, "
            + "l.name AS language_name, "
            + "ol.name AS original_language_name "
            + "FROM film f "
            + "JOIN language l ON f.language_id = l.language_id "
            + "LEFT JOIN language ol "
            + "ON f.original_language_id = ol.language_id ";

    @Override
    protected void ejecutarPost(Film objeto) throws SQLException {
        String sql = "INSERT INTO film "
                + "(title, description, release_year, language_id, "
                + "original_language_id, rental_duration, rental_rate, "
                + "length, replacement_cost, rating, special_features) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            prepararDatos(ps, objeto);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    objeto.setFilmId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    protected Film ejecutarGet(Object id) throws SQLException {
        String sql = CONSULTA + "WHERE f.film_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirFilm(rs);
                }
            }
        }

        return null;
    }

    @Override
    protected List<Film> ejecutarGetTodos() throws SQLException {
        List<Film> lista = new ArrayList<>();
        String sql = CONSULTA + "ORDER BY f.film_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirFilm(rs));
            }
        }

        return lista;
    }

    @Override
    protected void ejecutarPut(Film objeto) throws SQLException {
        String sql = "UPDATE film SET title = ?, description = ?, "
                + "release_year = ?, language_id = ?, "
                + "original_language_id = ?, rental_duration = ?, "
                + "rental_rate = ?, length = ?, replacement_cost = ?, "
                + "rating = ?, special_features = ? "
                + "WHERE film_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            prepararDatos(ps, objeto);
            ps.setInt(12, objeto.getFilmId());
            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {
        String sql = "DELETE FROM film WHERE film_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());
            ps.executeUpdate();
        }
    }

    private void prepararDatos(PreparedStatement ps, Film film)
            throws SQLException {

        ps.setString(1, film.getTitle());
        ps.setString(2, film.getDescription());

        if (film.getReleaseYear() == null) {
            ps.setNull(3, Types.INTEGER);
        } else {
            ps.setInt(3, film.getReleaseYear());
        }

        ps.setInt(4, film.getLanguage().getLanguageId());

        if (film.getOriginalLanguage() == null) {
            ps.setNull(5, Types.SMALLINT);
        } else {
            ps.setInt(5, film.getOriginalLanguage().getLanguageId());
        }

        ps.setInt(6, film.getRentalDuration());
        ps.setBigDecimal(7, film.getRentalRate());

        if (film.getLength() == null) {
            ps.setNull(8, Types.SMALLINT);
        } else {
            ps.setInt(8, film.getLength());
        }

        ps.setBigDecimal(9, film.getReplacementCost());
        ps.setString(10, film.getRating());
        ps.setString(11, film.getSpecialFeatures());
    }

    private Film convertirFilm(ResultSet rs) throws SQLException {
        Film film = new Film();

        Language idioma = new Language();
        idioma.setLanguageId(rs.getInt("language_id"));
        idioma.setName(rs.getString("language_name"));

        Language idiomaOriginal = null;

        int idOriginal = rs.getInt("original_language_id");

        if (!rs.wasNull()) {
            idiomaOriginal = new Language();
            idiomaOriginal.setLanguageId(idOriginal);
            idiomaOriginal.setName(
                    rs.getString("original_language_name")
            );
        }

        film.setFilmId(rs.getInt("film_id"));
        film.setTitle(rs.getString("title"));
        film.setDescription(rs.getString("description"));

        int year = rs.getInt("release_year");
        film.setReleaseYear(rs.wasNull() ? null : year);

        film.setLanguage(idioma);
        film.setOriginalLanguage(idiomaOriginal);
        film.setRentalDuration(rs.getInt("rental_duration"));
        film.setRentalRate(rs.getBigDecimal("rental_rate"));

        int length = rs.getInt("length");
        film.setLength(rs.wasNull() ? null : length);

        film.setReplacementCost(rs.getBigDecimal("replacement_cost"));
        film.setRating(rs.getString("rating"));
        film.setSpecialFeatures(rs.getString("special_features"));
        film.setLastUpdate(
                rs.getTimestamp("last_update").toLocalDateTime()
        );

        return film;
    }
}

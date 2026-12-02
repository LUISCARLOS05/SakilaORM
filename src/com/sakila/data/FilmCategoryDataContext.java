package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Category;
import com.sakila.models.Film;
import com.sakila.models.FilmCategory;

public final class FilmCategoryDataContext extends DataContext<FilmCategory> {

    @Override
    protected void ejecutarPost(FilmCategory relacion) throws SQLException {
        String sql = "INSERT INTO film_category (category_id, film_id) VALUES (?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            prepararDatos(ps, relacion);
            ps.executeUpdate();
        }
    }

    @Override
    protected FilmCategory ejecutarGet(Object id) throws SQLException {
        Object[] ids = (Object[]) id;
        String sql = consultarBase() + " WHERE fc.category_id = ? AND fc.film_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, (Integer) ids[0]);
            ps.setInt(2, (Integer) ids[1]);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirRelacion(rs);
                }
            }
        }
        return null;
    }

    @Override
    protected List<FilmCategory> ejecutarGetTodos() throws SQLException {
        List<FilmCategory> relaciones = new ArrayList<>();

        String sql = consultarBase() + " ORDER BY fc.category_id, fc.film_id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                relaciones.add(convertirRelacion(rs));
            }
        }
        return relaciones;
    }

    @Override
    protected void ejecutarPut(FilmCategory relacion) throws SQLException {
        String sql = "UPDATE film_category SET last_update = CURRENT_TIMESTAMP "
                + "WHERE category_id = ? AND film_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, relacion.getCategory().getCategoryId());
            ps.setInt(2, relacion.getFilm().getFilmId());
            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {
        Object[] ids = (Object[]) id;

        String sql = "DELETE FROM film_category WHERE category_id = ? AND film_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, (Integer) ids[0]);
            ps.setInt(2, (Integer) ids[1]);
            ps.executeUpdate();
        }
    }

    private String consultarBase() {
        return "SELECT fc.category_id, fc.film_id, fc.last_update, "
                + "c.name, f.title "
                + "FROM film_category fc "
                + "INNER JOIN category c ON fc.category_id = c.category_id "
                + "INNER JOIN film f ON fc.film_id = f.film_id";
    }

    private void prepararDatos(PreparedStatement ps, FilmCategory relacion)
            throws SQLException {
        if (relacion.getCategory() == null || relacion.getFilm() == null) {
            throw new SQLException("La relación requiere una categoría y una película.");
        }

        ps.setInt(1, relacion.getCategory().getCategoryId());
        ps.setInt(2, relacion.getFilm().getFilmId());
    }

    private FilmCategory convertirRelacion(ResultSet rs) throws SQLException {
        FilmCategory relacion = new FilmCategory();

        Category category = new Category();
        category.setCategoryId(rs.getInt("category_id"));
        category.setName(rs.getString("name"));

        Film film = new Film();
        film.setFilmId(rs.getInt("film_id"));
        film.setTitle(rs.getString("title"));

        relacion.setCategory(category);
        relacion.setFilm(film);

        Timestamp fecha = rs.getTimestamp("last_update");
        if (fecha != null) {
            relacion.setLastUpdate(fecha.toLocalDateTime());
        }

        return relacion;
    }
}
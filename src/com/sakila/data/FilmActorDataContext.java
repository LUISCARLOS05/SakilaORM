
package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Actor;
import com.sakila.models.Film;
import com.sakila.models.FilmActor;

public final class FilmActorDataContext extends DataContext<FilmActor> {

    @Override
    protected void ejecutarPost(FilmActor relacion) throws SQLException {

        String sql = "INSERT INTO film_actor (actor_id, film_id) VALUES (?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            prepararDatos(ps, relacion);
            ps.executeUpdate();
        }
    }

    @Override
    protected FilmActor ejecutarGet(Object id) throws SQLException {

        Object[] ids = (Object[]) id;

        String sql = consultarBase()
                + " WHERE fa.actor_id = ? AND fa.film_id = ?";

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
    protected List<FilmActor> ejecutarGetTodos() throws SQLException {

        List<FilmActor> relaciones = new ArrayList<>();

        String sql = consultarBase()
                + " ORDER BY fa.actor_id, fa.film_id";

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
    protected void ejecutarPut(FilmActor relacion) throws SQLException {

        String sql = "UPDATE film_actor SET last_update = CURRENT_TIMESTAMP "
                + "WHERE actor_id = ? AND film_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, relacion.getActor().getActorId());
            ps.setInt(2, relacion.getFilm().getFilmId());

            ps.executeUpdate();
        }
    }

    @Override
    protected void ejecutarDelete(Object id) throws SQLException {

        Object[] ids = (Object[]) id;

        String sql = "DELETE FROM film_actor "
                + "WHERE actor_id = ? AND film_id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, (Integer) ids[0]);
            ps.setInt(2, (Integer) ids[1]);

            ps.executeUpdate();
        }
    }

    private String consultarBase() {

        return "SELECT fa.actor_id, fa.film_id, fa.last_update, "
                + "a.first_name, a.last_name, "
                + "f.title "
                + "FROM film_actor fa "
                + "INNER JOIN actor a ON fa.actor_id = a.actor_id "
                + "INNER JOIN film f ON fa.film_id = f.film_id";
    }

    private void prepararDatos(PreparedStatement ps, FilmActor relacion)
            throws SQLException {

        if (relacion.getActor() == null || relacion.getFilm() == null) {
            throw new SQLException("La relación requiere un actor y una película.");
        }

        ps.setInt(1, relacion.getActor().getActorId());
        ps.setInt(2, relacion.getFilm().getFilmId());
    }

    private FilmActor convertirRelacion(ResultSet rs) throws SQLException {

        FilmActor relacion = new FilmActor();

        Actor actor = new Actor();
        actor.setActorId(rs.getInt("actor_id"));
        actor.setFirstName(rs.getString("first_name"));
        actor.setLastName(rs.getString("last_name"));

        Film film = new Film();
        film.setFilmId(rs.getInt("film_id"));
        film.setTitle(rs.getString("title"));

        relacion.setActor(actor);
        relacion.setFilm(film);

        Timestamp fecha = rs.getTimestamp("last_update");

        if (fecha != null) {
            relacion.setLastUpdate(fecha.toLocalDateTime());
        }

        return relacion;
    }
}


package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.sakila.models.Actor;

/**
 * Gestiona las operaciones CRUD de la tabla actor de Sakila.
 *
 * Permite registrar, consultar, actualizar y eliminar actores
 * mediante conexiones JDBC con la base de datos.
 *
 * @author SakilaORM
 * @version 1.0
 */
public final class ActorDataContext extends DataContext<Actor> {

    /**
     * Registra un actor nuevo y obtiene su identificador generado.
     *
     * @param objeto actor que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    @Override
    protected void ejecutarPost(Actor objeto) throws SQLException {
        String sql = "INSERT INTO actor (first_name, last_name) VALUES (?, ?)";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, objeto.getFirstName());
            ps.setString(2, objeto.getLastName());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    objeto.setActorId(rs.getInt(1));
                }
            }
        }
    }

    /**
     * Busca un actor mediante su clave primaria.
     *
     * @param id identificador del actor que se desea consultar
     * @return actor encontrado o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    @Override
    protected Actor ejecutarGet(Object id) throws SQLException {
        String sql = "SELECT * FROM actor WHERE actor_id = ?";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirActor(rs);
                }
            }
        }

        return null;
    }

    /**
     * Consulta todos los actores registrados.
     *
     * @return lista con los actores encontrados
     * @throws SQLException si ocurre un error durante la consulta
     */
    @Override
    protected List<Actor> ejecutarGetTodos() throws SQLException {
        List<Actor> actores = new ArrayList<>();
        String sql = "SELECT * FROM actor ORDER BY actor_id";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                actores.add(convertirActor(rs));
            }
        }

        return actores;
    }

    /**
     * Actualiza los datos de un actor existente.
     *
     * @param objeto actor con los datos que se desean actualizar
     * @throws SQLException si ocurre un error durante la actualización
     */
    @Override
    protected void ejecutarPut(Actor objeto) throws SQLException {
        String sql = "UPDATE actor SET first_name = ?, last_name = ? WHERE actor_id = ?";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, objeto.getFirstName());
            ps.setString(2, objeto.getLastName());
            ps.setInt(3, objeto.getActorId());
            ps.executeUpdate();
        }
    }

    /**
     * Elimina un actor respetando las restricciones de claves foráneas.
     *
     * @param id identificador del actor que se desea eliminar
     * @throws SQLException si ocurre un error durante la eliminación
     */
    @Override
    protected void ejecutarDelete(Object id) throws SQLException {
        String sql = "DELETE FROM actor WHERE actor_id = ?";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, ((Number) id).intValue());
            ps.executeUpdate();
        }
    }

    /**
     * Convierte una fila de la tabla actor en un objeto Actor.
     *
     * @param rs conjunto de resultados obtenido de la consulta SQL
     * @return objeto Actor con los datos de la fila
     * @throws SQLException si ocurre un error al leer los resultados
     */
    private Actor convertirActor(ResultSet rs) throws SQLException {
        Actor actor = new Actor();

        actor.setActorId(rs.getInt("actor_id"));
        actor.setFirstName(rs.getString("first_name"));
        actor.setLastName(rs.getString("last_name"));

        Timestamp fecha = rs.getTimestamp("last_update");

        if (fecha != null) {
            actor.setLastUpdate(fecha.toLocalDateTime());
        }

        return actor;
    }

}

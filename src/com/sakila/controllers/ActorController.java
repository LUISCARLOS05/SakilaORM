package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.ActorDataContext;
import com.sakila.models.Actor;

public class ActorController {

    private final ActorDataContext contexto;

    public ActorController() {
        contexto = new ActorDataContext();
    }

    public List<Actor> listarActores() throws SQLException {
        return contexto.get();
    }

    public Actor buscarActor(int id) throws SQLException {
        return contexto.get(id);
    }

    public void registrarActor(Actor actor) throws SQLException {
        contexto.post(actor);
    }

    public void actualizarActor(Actor actor) throws SQLException {
        contexto.put(actor);
    }

    public void eliminarActor(int id) throws SQLException {
        Actor actor = contexto.get(id);

        if (actor == null) {
            throw new SQLException("No se encontró el actor.");
        }

        contexto.delete(id);
    }
}

package com.sakila.data;

import java.sql.SQLException;
import java.util.List;

import com.sakila.models.Entity;

public abstract class DataContext<T extends Entity> implements iDatapost<T> {

    protected abstract void ejecutarPost(T objeto) throws SQLException;

    protected abstract T ejecutarGet(Object id) throws SQLException;

    protected abstract List<T> ejecutarGetTodos() throws SQLException;

    protected abstract void ejecutarPut(T objeto) throws SQLException;

    protected abstract void ejecutarDelete(Object id) throws SQLException;

    @Override
    public final void post(T objeto) throws SQLException {
        ejecutarPost(objeto);
    }

    @Override
    public final T get(Object id) throws SQLException {
        return ejecutarGet(id);
    }

    @Override
    public final List<T> get() throws SQLException {
        return ejecutarGetTodos();
    }

    @Override
    public final void put(T objeto) throws SQLException {
        ejecutarPut(objeto);
    }

    @Override
    public final void delete(Object id) throws SQLException {
        ejecutarDelete(id);
    }
}

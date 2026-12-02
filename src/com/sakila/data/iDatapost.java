
package com.sakila.data;

import java.sql.SQLException;
import java.util.List;

public interface iDatapost<T> {

    void post(T objeto) throws SQLException;

    T get(Object id) throws SQLException;

    List<T> get() throws SQLException;

    void put(T objeto) throws SQLException;

    void delete(Object id) throws SQLException;
}

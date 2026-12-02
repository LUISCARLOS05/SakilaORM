
package com.sakila.controllers;

import java.sql.SQLException;
import java.util.List;

import com.sakila.data.LanguageDataContext;
import com.sakila.models.Language;

/**
 * Controlador encargado de administrar las operaciones
 * relacionadas con los idiomas de la base de datos Sakila.
 *
 * Se comunica con LanguageDataContext para registrar,
 * consultar, actualizar y eliminar idiomas.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class LanguageController {

    /** Contexto encargado del acceso a los datos de idiomas. */
    private final LanguageDataContext contexto;

    /**
     * Construye el controlador e inicializa su contexto de datos.
     */
    public LanguageController() {
        contexto = new LanguageDataContext();
    }

    /**
     * Obtiene todos los idiomas registrados.
     *
     * @return lista de idiomas
     * @throws SQLException si ocurre un error durante la consulta
     */
    public List<Language> listarIdiomas() throws SQLException {
        return contexto.get();
    }

    /**
     * Busca un idioma mediante su identificador.
     *
     * @param id identificador del idioma
     * @return idioma encontrado o null si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Language buscarIdioma(int id) throws SQLException {
        return contexto.get(id);
    }

    /**
     * Registra un nuevo idioma.
     *
     * @param idioma idioma que se desea registrar
     * @throws SQLException si ocurre un error durante la inserción
     */
    public void registrarIdioma(Language idioma) throws SQLException {
        contexto.post(idioma);
    }

    /**
     * Actualiza los datos de un idioma existente.
     *
     * @param idioma idioma con los datos actualizados
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizarIdioma(Language idioma) throws SQLException {
        contexto.put(idioma);
    }

    /**
     * Elimina un idioma mediante su identificador.
     *
     * @param id identificador del idioma que se desea eliminar
     * @throws SQLException si ocurre un error durante la eliminación
     */
    public void eliminarIdioma(int id) throws SQLException {
        contexto.delete(id);
    }

}


package com.sakila;

/**
 * Clase principal de la aplicación SakilaORM.
 *
 * Se encarga de iniciar el sistema mediante
 * la creación y ejecución del menú principal.
 *
 * @author SakilaORM
 * @version 1.0
 */
public class Main {

    /**
     * Método principal que inicia la ejecución
     * de la aplicación SakilaORM.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {

        MenuPrincipal menu = new MenuPrincipal();

        menu.iniciar();

    }

}

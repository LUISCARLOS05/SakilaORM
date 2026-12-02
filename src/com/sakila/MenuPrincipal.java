
package com.sakila;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

import com.sakila.controllers.ActorController;
import com.sakila.controllers.AddressController;
import com.sakila.controllers.CityController;
import com.sakila.controllers.CountryController;
import com.sakila.controllers.CategoryController;
import com.sakila.controllers.FilmController;
import com.sakila.controllers.LanguageController;
import com.sakila.controllers.InventoryController;
import com.sakila.controllers.CustomerController;
import com.sakila.controllers.RentalController;
import com.sakila.controllers.StaffController;

import com.sakila.models.Customer;
import com.sakila.models.Actor;
import com.sakila.models.Address;
import com.sakila.models.City;
import com.sakila.models.Country;
import com.sakila.models.Category;
import com.sakila.models.Film;
import com.sakila.models.Language;
import com.sakila.models.Inventory;
import com.sakila.models.Rental;
import com.sakila.models.Staff;

import com.sakila.reports.ReporteGeneral;
import com.sakila.reports.ExportadorReportes;
import com.sakila.reports.ExportadorJSON;

public class MenuPrincipal {

    private final Scanner teclado = new Scanner(System.in);

    private final ActorController actorController = new ActorController();
    private final CustomerController customerController = new CustomerController();
    private final AddressController addressController = new AddressController();
    private final CityController cityController = new CityController();
    private final CountryController countryController = new CountryController();
    private final CategoryController categoryController = new CategoryController();
    private final FilmController filmController = new FilmController();
    private final LanguageController languageController = new LanguageController();
    private final InventoryController inventoryController = new InventoryController();
    private final RentalController rentalController = new RentalController();
    private final StaffController staffController = new StaffController();

    private final ReporteGeneral reportes = new ReporteGeneral();
    private final ExportadorReportes exportadorCSV = new ExportadorReportes();
    private final ExportadorJSON exportadorJSON = new ExportadorJSON();

    public void iniciar() {
        int opcion;

        do {
            System.out.println("\n================================");
            System.out.println("          SAKILA ORM");
            System.out.println("================================");
            System.out.println("1. Gestion de registros (CRUD)");
            System.out.println("2. Reportes y estadisticas");
            System.out.println("3. Exportar datos CSV");
            System.out.println("4. Exportar datos JSON");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1: menuCRUD(); break;
                case 2: menuReportes(); break;
                case 3: exportadorCSV.exportarTodasLasTablasCSV(); break;
                case 4: exportadorJSON.exportarTodasLasTablasJSON(); break;
                case 0: System.out.println("Saliendo del sistema..."); break;
                default: System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void menuCRUD() {
        int opcion;

        do {
            System.out.println("\n===== GESTION DE REGISTROS =====");
            System.out.println("1. Actores");
            System.out.println("2. Direcciones");
            System.out.println("3. Paises");
            System.out.println("4. Ciudades");
            System.out.println("5. Categorias");
            System.out.println("6. Peliculas");
            System.out.println("7. Inventario");
            System.out.println("8. Clientes");
            System.out.println("9. Alquileres");
            System.out.println("10. Empleados");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1: menuActores(); break;
                case 2: menuDirecciones(); break;
                case 3: menuPaises(); break;
                case 4: menuCiudades(); break;
                case 5: menuCategorias(); break;
                case 6: menuPeliculas(); break;
                case 7: menuInventario(); break;
                case 8: menuClientes(); break;
                case 9: menuAlquileres(); break;
                case 10: menuEmpleados(); break;
                case 0: break;
                default: System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    // ==============================
    // GESTION DE ACTORES
    // ==============================

    private void menuActores() {
        int opcion;

        do {
            System.out.println("\n===== GESTION DE ACTORES =====");
            System.out.println("1. Listar actores");
            System.out.println("2. Buscar actor");
            System.out.println("3. Registrar actor");
            System.out.println("4. Actualizar actor");
            System.out.println("5. Eliminar actor");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1: listarActores(); break;
                    case 2: buscarActor(); break;
                    case 3: registrarActor(); break;
                    case 4: actualizarActor(); break;
                    case 5: eliminarActor(); break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private void listarActores() throws SQLException {
        List<Actor> actores = actorController.listarActores();

        System.out.println("\n===== LISTA DE ACTORES =====");

        for (Actor actor : actores) {
            System.out.println("ID: " + actor.getActorId()
                    + " | Nombre: " + actor.getFirstName()
                    + " | Apellido: " + actor.getLastName());
        }

        System.out.println("Total de actores: " + actores.size());
    }

    private void buscarActor() throws SQLException {
        System.out.print("Introduzca el ID del actor: ");
        int id = leerEntero();

        Actor actor = actorController.buscarActor(id);

        if (actor != null) {
            System.out.println("ID: " + actor.getActorId());
            System.out.println("Nombre: " + actor.getFirstName());
            System.out.println("Apellido: " + actor.getLastName());
        } else {
            System.out.println("No se encontro el actor.");
        }
    }

    private void registrarActor() throws SQLException {
        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Apellido: ");
        String apellido = teclado.nextLine();

        Actor actor = new Actor();
        actor.setFirstName(nombre);
        actor.setLastName(apellido);

        actorController.registrarActor(actor);

        System.out.println("Actor registrado. ID: " + actor.getActorId());
    }

    private void actualizarActor() throws SQLException {
        System.out.print("ID del actor: ");
        int id = leerEntero();

        Actor actor = actorController.buscarActor(id);

        if (actor == null) {
            System.out.println("No se encontro el actor.");
            return;
        }

        System.out.print("Nuevo nombre: ");
        actor.setFirstName(teclado.nextLine());

        System.out.print("Nuevo apellido: ");
        actor.setLastName(teclado.nextLine());

        actorController.actualizarActor(actor);

        System.out.println("Actor actualizado correctamente.");
    }

    private void eliminarActor() throws SQLException {
        System.out.print("ID del actor: ");
        int id = leerEntero();

        Actor actor = actorController.buscarActor(id);

        if (actor == null) {
            System.out.println("No se encontro el actor.");
            return;
        }

        actorController.eliminarActor(id);

        System.out.println("Actor eliminado correctamente.");
    }

    // ==============================
    // GESTION DE DIRECCIONES
    // ==============================

    private void menuDirecciones() {
        int opcion;

        do {
            System.out.println("\n===== GESTION DE DIRECCIONES =====");
            System.out.println("1. Listar direcciones");
            System.out.println("2. Buscar direccion");
            System.out.println("3. Registrar direccion");
            System.out.println("4. Actualizar direccion");
            System.out.println("5. Eliminar direccion");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1: listarDirecciones(); break;
                    case 2: buscarDireccion(); break;
                    case 3: registrarDireccion(); break;
                    case 4: actualizarDireccion(); break;
                    case 5: eliminarDireccion(); break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private void listarDirecciones() throws SQLException {
        List<Address> direcciones = addressController.listarDirecciones();

        System.out.println("\n===== LISTA DE DIRECCIONES =====");

        for (Address direccion : direcciones) {
            System.out.println("ID: " + direccion.getAddressId()
                    + " | Direccion: " + direccion.getAddress()
                    + " | Distrito: " + direccion.getDistrict()
                    + " | Ciudad: " + direccion.getCity().getCity()
                    + " | Telefono: " + direccion.getPhone());
        }

        System.out.println("Total de direcciones: " + direcciones.size());
    }

    private void buscarDireccion() throws SQLException {
        System.out.print("ID de la direccion: ");
        int id = leerEntero();

        Address direccion = addressController.buscarDireccion(id);

        if (direccion != null) {
            mostrarDireccion(direccion);
        } else {
            System.out.println("No se encontro la direccion.");
        }
    }

    private void registrarDireccion() throws SQLException {
        Address direccion = new Address();

        System.out.print("Direccion: ");
        direccion.setAddress(teclado.nextLine());

        System.out.print("Direccion adicional: ");
        direccion.setAddress2(teclado.nextLine());

        System.out.print("Distrito: ");
        direccion.setDistrict(teclado.nextLine());

        System.out.print("Codigo postal: ");
        direccion.setPostalCode(teclado.nextLine());

        System.out.print("Telefono: ");
        direccion.setPhone(teclado.nextLine());

        City ciudad = seleccionarCiudad();

        if (ciudad == null) {
            System.out.println("Registro cancelado: ciudad no valida.");
            return;
        }

        direccion.setCity(ciudad);

        addressController.registrarDireccion(direccion);

        System.out.println("Direccion registrada. ID: " + direccion.getAddressId());
    }

    private void actualizarDireccion() throws SQLException {
        System.out.print("ID de la direccion: ");
        int id = leerEntero();

        Address direccion = addressController.buscarDireccion(id);

        if (direccion == null) {
            System.out.println("No se encontro la direccion.");
            return;
        }

        mostrarDireccion(direccion);

        System.out.print("Nueva direccion: ");
        direccion.setAddress(teclado.nextLine());

        System.out.print("Direccion adicional: ");
        direccion.setAddress2(teclado.nextLine());

        System.out.print("Nuevo distrito: ");
        direccion.setDistrict(teclado.nextLine());

        System.out.print("Nuevo codigo postal: ");
        direccion.setPostalCode(teclado.nextLine());

        System.out.print("Nuevo telefono: ");
        direccion.setPhone(teclado.nextLine());

        System.out.println("Seleccione la nueva ciudad:");

        City ciudad = seleccionarCiudad();

        if (ciudad == null) {
            System.out.println("Actualizacion cancelada.");
            return;
        }

        direccion.setCity(ciudad);

        addressController.actualizarDireccion(direccion);

        System.out.println("Direccion actualizada correctamente.");
    }

    private void eliminarDireccion() throws SQLException {
        System.out.print("ID de la direccion: ");
        int id = leerEntero();

        Address direccion = addressController.buscarDireccion(id);

        if (direccion == null) {
            System.out.println("No se encontro la direccion.");
            return;
        }

        addressController.eliminarDireccion(id);

        System.out.println("Direccion eliminada correctamente.");
    }

    private City seleccionarCiudad() throws SQLException {
        List<City> ciudades = cityController.listarCiudades();

        System.out.println("\n===== CIUDADES DISPONIBLES =====");

        for (City ciudad : ciudades) {
            System.out.println("ID: " + ciudad.getCityId()
                    + " | Ciudad: " + ciudad.getCity()
                    + " | Pais: " + ciudad.getCountry().getCountry());
        }

        System.out.print("Introduzca el ID de la ciudad: ");
        int id = leerEntero();

        return cityController.buscarCiudad(id);
    }

    private void mostrarDireccion(Address direccion) {
        System.out.println("ID: " + direccion.getAddressId());
        System.out.println("Direccion: " + direccion.getAddress());
        System.out.println("Direccion adicional: " + direccion.getAddress2());
        System.out.println("Distrito: " + direccion.getDistrict());
        System.out.println("Ciudad: " + direccion.getCity().getCity());
        System.out.println("Telefono: " + direccion.getPhone());
        System.out.println("Codigo postal: " + direccion.getPostalCode());
    }

    // ==============================
    // GESTION DE PAISES
    // ==============================

    private void menuPaises() {
        int opcion;

        do {
            System.out.println("\n===== GESTION DE PAISES =====");
            System.out.println("1. Listar paises");
            System.out.println("2. Buscar pais");
            System.out.println("3. Registrar pais");
            System.out.println("4. Actualizar pais");
            System.out.println("5. Eliminar pais");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1: listarPaises(); break;
                    case 2: buscarPais(); break;
                    case 3: registrarPais(); break;
                    case 4: actualizarPais(); break;
                    case 5: eliminarPais(); break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private void listarPaises() throws SQLException {
        List<Country> paises = countryController.listarPaises();

        System.out.println("\n===== LISTA DE PAISES =====");

        for (Country pais : paises) {
            System.out.println("ID: " + pais.getCountryId()
                    + " | Pais: " + pais.getCountry());
        }

        System.out.println("Total de paises: " + paises.size());
    }

    private void buscarPais() throws SQLException {
        System.out.print("ID del pais: ");
        int id = leerEntero();

        Country pais = countryController.buscarPais(id);

        if (pais != null) {
            System.out.println("ID: " + pais.getCountryId());
            System.out.println("Pais: " + pais.getCountry());
        } else {
            System.out.println("No se encontro el pais.");
        }
    }

    private void registrarPais() throws SQLException {
        System.out.print("Nombre del pais: ");
        String nombre = teclado.nextLine();

        Country pais = new Country();
        pais.setCountry(nombre);

        countryController.registrarPais(pais);

        System.out.println("Pais registrado. ID: " + pais.getCountryId());
    }

    private void actualizarPais() throws SQLException {
        System.out.print("ID del pais: ");
        int id = leerEntero();

        Country pais = countryController.buscarPais(id);

        if (pais == null) {
            System.out.println("No se encontro el pais.");
            return;
        }

        System.out.println("Pais actual: " + pais.getCountry());
        System.out.print("Nuevo nombre: ");
        pais.setCountry(teclado.nextLine());

        countryController.actualizarPais(pais);

        System.out.println("Pais actualizado correctamente.");
    }

    private void eliminarPais() throws SQLException {
        System.out.print("ID del pais: ");
        int id = leerEntero();

        Country pais = countryController.buscarPais(id);

        if (pais == null) {
            System.out.println("No se encontro el pais.");
            return;
        }

        countryController.eliminarPais(id);

        System.out.println("Pais eliminado correctamente.");
    }

    // ==============================
    // GESTION DE CIUDADES
    // ==============================

    private void menuCiudades() {
        int opcion;

        do {
            System.out.println("\n===== GESTION DE CIUDADES =====");
            System.out.println("1. Listar ciudades");
            System.out.println("2. Buscar ciudad");
            System.out.println("3. Registrar ciudad");
            System.out.println("4. Actualizar ciudad");
            System.out.println("5. Eliminar ciudad");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1: listarCiudades(); break;
                    case 2: buscarCiudad(); break;
                    case 3: registrarCiudad(); break;
                    case 4: actualizarCiudad(); break;
                    case 5: eliminarCiudad(); break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private void listarCiudades() throws SQLException {
        List<City> ciudades = cityController.listarCiudades();

        System.out.println("\n===== LISTA DE CIUDADES =====");

        for (City ciudad : ciudades) {
            System.out.println("ID: " + ciudad.getCityId()
                    + " | Ciudad: " + ciudad.getCity()
                    + " | Pais: " + ciudad.getCountry().getCountry());
        }

        System.out.println("Total de ciudades: " + ciudades.size());
    }

    private void buscarCiudad() throws SQLException {
        System.out.print("ID de la ciudad: ");
        int id = leerEntero();

        City ciudad = cityController.buscarCiudad(id);

        if (ciudad != null) {
            mostrarCiudad(ciudad);
        } else {
            System.out.println("No se encontro la ciudad.");
        }
    }

    private void registrarCiudad() throws SQLException {
        System.out.print("Nombre de la ciudad: ");
        String nombre = teclado.nextLine();

        Country pais = seleccionarPais();

        if (pais == null) {
            System.out.println("Registro cancelado: pais no valido.");
            return;
        }

        City ciudad = new City();
        ciudad.setCity(nombre);
        ciudad.setCountry(pais);

        cityController.registrarCiudad(ciudad);

        System.out.println("Ciudad registrada. ID: " + ciudad.getCityId());
    }

    private void actualizarCiudad() throws SQLException {
        System.out.print("ID de la ciudad: ");
        int id = leerEntero();

        City ciudad = cityController.buscarCiudad(id);

        if (ciudad == null) {
            System.out.println("No se encontro la ciudad.");
            return;
        }

        mostrarCiudad(ciudad);

        System.out.print("Nuevo nombre de la ciudad: ");
        ciudad.setCity(teclado.nextLine());

        System.out.println("Seleccione el nuevo pais:");
        Country pais = seleccionarPais();

        if (pais == null) {
            System.out.println("Actualizacion cancelada.");
            return;
        }

        ciudad.setCountry(pais);

        cityController.actualizarCiudad(ciudad);

        System.out.println("Ciudad actualizada correctamente.");
    }

    private void eliminarCiudad() throws SQLException {
        System.out.print("ID de la ciudad: ");
        int id = leerEntero();

        City ciudad = cityController.buscarCiudad(id);

        if (ciudad == null) {
            System.out.println("No se encontro la ciudad.");
            return;
        }

        cityController.eliminarCiudad(id);

        System.out.println("Ciudad eliminada correctamente.");
    }

    private Country seleccionarPais() throws SQLException {
        List<Country> paises = countryController.listarPaises();

        System.out.println("\n===== PAISES DISPONIBLES =====");

        for (Country pais : paises) {
            System.out.println("ID: " + pais.getCountryId()
                    + " | Pais: " + pais.getCountry());
        }

        System.out.print("Introduzca el ID del pais: ");
        int id = leerEntero();

        return countryController.buscarPais(id);
    }

    private void mostrarCiudad(City ciudad) {
        System.out.println("ID: " + ciudad.getCityId());
        System.out.println("Ciudad: " + ciudad.getCity());
        System.out.println("Pais: " + ciudad.getCountry().getCountry());
    }

    // ==============================
    // GESTION DE CATEGORIAS
    // ==============================

    private void menuCategorias() {
        int opcion;

        do {
            System.out.println("\n===== GESTION DE CATEGORIAS =====");
            System.out.println("1. Listar categorias");
            System.out.println("2. Buscar categoria");
            System.out.println("3. Registrar categoria");
            System.out.println("4. Actualizar categoria");
            System.out.println("5. Eliminar categoria");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1: listarCategorias(); break;
                    case 2: buscarCategoria(); break;
                    case 3: registrarCategoria(); break;
                    case 4: actualizarCategoria(); break;
                    case 5: eliminarCategoria(); break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private void listarCategorias() throws SQLException {
        List<Category> categorias = categoryController.listarCategorias();

        System.out.println("\n===== LISTA DE CATEGORIAS =====");

        for (Category categoria : categorias) {
            System.out.println("ID: " + categoria.getCategoryId()
                    + " | Nombre: " + categoria.getName());
        }

        System.out.println("Total de categorias: " + categorias.size());
    }

    private void buscarCategoria() throws SQLException {
        System.out.print("ID de la categoria: ");
        int id = leerEntero();

        Category categoria = categoryController.buscarCategoria(id);

        if (categoria != null) {
            System.out.println("ID: " + categoria.getCategoryId());
            System.out.println("Nombre: " + categoria.getName());
        } else {
            System.out.println("No se encontro la categoria.");
        }
    }

    private void registrarCategoria() throws SQLException {
        System.out.print("Nombre de la categoria: ");
        String nombre = teclado.nextLine();

        Category categoria = new Category();
        categoria.setName(nombre);

        categoryController.registrarCategoria(categoria);

        System.out.println("Categoria registrada. ID: " + categoria.getCategoryId());
    }

    private void actualizarCategoria() throws SQLException {
        System.out.print("ID de la categoria: ");
        int id = leerEntero();

        Category categoria = categoryController.buscarCategoria(id);

        if (categoria == null) {
            System.out.println("No se encontro la categoria.");
            return;
        }

        System.out.println("Nombre actual: " + categoria.getName());

        System.out.print("Nuevo nombre: ");
        categoria.setName(teclado.nextLine());

        categoryController.actualizarCategoria(categoria);

        System.out.println("Categoria actualizada correctamente.");
    }

    private void eliminarCategoria() throws SQLException {
        System.out.print("ID de la categoria: ");
        int id = leerEntero();

        Category categoria = categoryController.buscarCategoria(id);

        if (categoria == null) {
            System.out.println("No se encontro la categoria.");
            return;
        }

        categoryController.eliminarCategoria(id);

        System.out.println("Categoria eliminada correctamente.");
    }

    // ==============================
    // GESTION DE PELICULAS
    // ==============================

    private void menuPeliculas() {
        int opcion;

        do {
            System.out.println("\n===== GESTION DE PELICULAS =====");
            System.out.println("1. Listar peliculas");
            System.out.println("2. Buscar pelicula");
            System.out.println("3. Registrar pelicula");
            System.out.println("4. Actualizar pelicula");
            System.out.println("5. Eliminar pelicula");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1: listarPeliculas(); break;
                    case 2: buscarPelicula(); break;
                    case 3: registrarPelicula(); break;
                    case 4: actualizarPelicula(); break;
                    case 5: eliminarPelicula(); break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private void listarPeliculas() throws SQLException {
        List<Film> peliculas = filmController.listarPeliculas();

        System.out.println("\n===== LISTA DE PELICULAS =====");

        for (Film pelicula : peliculas) {
            System.out.println("ID: " + pelicula.getFilmId()
                    + " | Titulo: " + pelicula.getTitle()
                    + " | Anio: " + pelicula.getReleaseYear()
                    + " | Idioma: " + pelicula.getLanguage().getName()
                    + " | Duracion: " + pelicula.getLength());
        }

        System.out.println("Total de peliculas: " + peliculas.size());
    }

    private void buscarPelicula() throws SQLException {
        System.out.print("ID de la pelicula: ");
        int id = leerEntero();

        Film pelicula = filmController.buscarPelicula(id);

        if (pelicula != null) {
            mostrarPelicula(pelicula);
        } else {
            System.out.println("No se encontro la pelicula.");
        }
    }

    private void registrarPelicula() throws SQLException {
        Film pelicula = new Film();

        System.out.print("Titulo: ");
        pelicula.setTitle(teclado.nextLine());

        System.out.print("Descripcion: ");
        pelicula.setDescription(teclado.nextLine());

        System.out.print("Anio de lanzamiento: ");
        pelicula.setReleaseYear(leerEntero());

        Language idioma = seleccionarIdioma();

        if (idioma == null) {
            System.out.println("Registro cancelado: idioma no valido.");
            return;
        }

        pelicula.setLanguage(idioma);

        System.out.println("Seleccione el idioma original (0 si no aplica):");
        Language idiomaOriginal = seleccionarIdiomaOpcional();

        pelicula.setOriginalLanguage(idiomaOriginal);

        System.out.print("Duracion del alquiler: ");
        pelicula.setRentalDuration(leerEntero());

        System.out.print("Precio del alquiler: ");
        pelicula.setRentalRate(new BigDecimal(teclado.nextLine()));

        System.out.print("Duracion de la pelicula en minutos: ");
        pelicula.setLength(leerEntero());

        System.out.print("Costo de reemplazo: ");
        pelicula.setReplacementCost(new BigDecimal(teclado.nextLine()));

        System.out.print("Clasificacion (G, PG, PG-13, R, NC-17): ");
        pelicula.setRating(teclado.nextLine());

        System.out.print("Caracteristicas especiales: ");
        pelicula.setSpecialFeatures(teclado.nextLine());

        filmController.registrarPelicula(pelicula);

        System.out.println("Pelicula registrada. ID: " + pelicula.getFilmId());
    }

    private void actualizarPelicula() throws SQLException {
        System.out.print("ID de la pelicula: ");
        int id = leerEntero();

        Film pelicula = filmController.buscarPelicula(id);

        if (pelicula == null) {
            System.out.println("No se encontro la pelicula.");
            return;
        }

        mostrarPelicula(pelicula);

        System.out.print("Nuevo titulo: ");
        pelicula.setTitle(teclado.nextLine());

        System.out.print("Nueva descripcion: ");
        pelicula.setDescription(teclado.nextLine());

        System.out.print("Nuevo anio de lanzamiento: ");
        pelicula.setReleaseYear(leerEntero());

        System.out.println("Seleccione el nuevo idioma:");
        Language idioma = seleccionarIdioma();

        if (idioma == null) {
            System.out.println("Actualizacion cancelada.");
            return;
        }

        pelicula.setLanguage(idioma);

        System.out.println("Seleccione el idioma original (0 si no aplica):");
        pelicula.setOriginalLanguage(seleccionarIdiomaOpcional());

        System.out.print("Nueva duracion del alquiler: ");
        pelicula.setRentalDuration(leerEntero());

        System.out.print("Nuevo precio del alquiler: ");
        pelicula.setRentalRate(new BigDecimal(teclado.nextLine()));

        System.out.print("Nueva duracion en minutos: ");
        pelicula.setLength(leerEntero());

        System.out.print("Nuevo costo de reemplazo: ");
        pelicula.setReplacementCost(new BigDecimal(teclado.nextLine()));

        System.out.print("Nueva clasificacion: ");
        pelicula.setRating(teclado.nextLine());

        System.out.print("Nuevas caracteristicas especiales: ");
        pelicula.setSpecialFeatures(teclado.nextLine());

        filmController.actualizarPelicula(pelicula);

        System.out.println("Pelicula actualizada correctamente.");
    }

    private void eliminarPelicula() throws SQLException {
        System.out.print("ID de la pelicula: ");
        int id = leerEntero();

        Film pelicula = filmController.buscarPelicula(id);

        if (pelicula == null) {
            System.out.println("No se encontro la pelicula.");
            return;
        }

        filmController.eliminarPelicula(id);

        System.out.println("Pelicula eliminada correctamente.");
    }

    private Language seleccionarIdioma() throws SQLException {
        List<Language> idiomas = languageController.listarIdiomas();

        System.out.println("\n===== IDIOMAS DISPONIBLES =====");

        for (Language idioma : idiomas) {
            System.out.println("ID: " + idioma.getLanguageId()
                    + " | Idioma: " + idioma.getName());
        }

        System.out.print("Introduzca el ID del idioma: ");
        int id = leerEntero();

        return languageController.buscarIdioma(id);
    }

    private Language seleccionarIdiomaOpcional() throws SQLException {
        List<Language> idiomas = languageController.listarIdiomas();

        System.out.println("\n===== IDIOMAS DISPONIBLES =====");

        for (Language idioma : idiomas) {
            System.out.println("ID: " + idioma.getLanguageId()
                    + " | Idioma: " + idioma.getName());
        }

        System.out.print("Introduzca el ID del idioma o 0 si no aplica: ");
        int id = leerEntero();

        if (id == 0) {
            return null;
        }

        return languageController.buscarIdioma(id);
    }

    private void mostrarPelicula(Film pelicula) {
        System.out.println("\n===== DATOS DE LA PELICULA =====");
        System.out.println("ID: " + pelicula.getFilmId());
        System.out.println("Titulo: " + pelicula.getTitle());
        System.out.println("Descripcion: " + pelicula.getDescription());
        System.out.println("Anio: " + pelicula.getReleaseYear());

        if (pelicula.getLanguage() != null) {
            System.out.println("Idioma: " + pelicula.getLanguage().getName());
        }

        if (pelicula.getOriginalLanguage() != null) {
            System.out.println("Idioma original: "
                    + pelicula.getOriginalLanguage().getName());
        }

        System.out.println("Duracion del alquiler: " + pelicula.getRentalDuration());
        System.out.println("Precio del alquiler: " + pelicula.getRentalRate());
        System.out.println("Duracion: " + pelicula.getLength());
        System.out.println("Costo de reemplazo: " + pelicula.getReplacementCost());
        System.out.println("Clasificacion: " + pelicula.getRating());
        System.out.println("Caracteristicas: " + pelicula.getSpecialFeatures());
    }

    // ==============================
    // GESTION DE INVENTARIO
    // ==============================

    private void menuInventario() {
        int opcion;

        do {
            System.out.println("\n===== GESTION DE INVENTARIO =====");
            System.out.println("1. Listar inventario");
            System.out.println("2. Buscar inventario");
            System.out.println("3. Registrar inventario");
            System.out.println("4. Actualizar inventario");
            System.out.println("5. Eliminar inventario");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1: listarInventario(); break;
                    case 2: buscarInventario(); break;
                    case 3: registrarInventario(); break;
                    case 4: actualizarInventario(); break;
                    case 5: eliminarInventario(); break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private void listarInventario() throws SQLException {
        List<Inventory> inventarios = inventoryController.listarInventario();

        System.out.println("\n===== LISTA DE INVENTARIO =====");

        for (Inventory inventario : inventarios) {
            System.out.println("ID: " + inventario.getInventoryId()
                    + " | Pelicula: " + inventario.getFilm().getTitle()
                    + " | Tienda: " + inventario.getStoreId());
        }

        System.out.println("Total de registros: " + inventarios.size());
    }

    private void buscarInventario() throws SQLException {
        System.out.print("ID del inventario: ");
        int id = leerEntero();

        Inventory inventario = inventoryController.buscarInventario(id);

        if (inventario != null) {
            mostrarInventario(inventario);
        } else {
            System.out.println("No se encontro el registro.");
        }
    }

    private void registrarInventario() throws SQLException {
        System.out.println("\n===== PELICULAS DISPONIBLES =====");

        List<Film> peliculas = filmController.listarPeliculas();

        for (Film pelicula : peliculas) {
            System.out.println("ID: " + pelicula.getFilmId()
                    + " | Titulo: " + pelicula.getTitle());
        }

        System.out.print("ID de la pelicula: ");
        int idFilm = leerEntero();

        Film pelicula = filmController.buscarPelicula(idFilm);

        if (pelicula == null) {
            System.out.println("No se encontro la pelicula.");
            return;
        }

        System.out.print("ID de la tienda (1 o 2): ");
        int tienda = leerEntero();

        if (tienda != 1 && tienda != 2) {
            System.out.println("Tienda no valida.");
            return;
        }

        Inventory inventario = new Inventory();
        inventario.setFilm(pelicula);
        inventario.setStoreId(tienda);

        inventoryController.registrarInventario(inventario);

        System.out.println("Inventario registrado. ID: "
                + inventario.getInventoryId());
    }

    private void actualizarInventario() throws SQLException {
        System.out.print("ID del inventario: ");
        int id = leerEntero();

        Inventory inventario = inventoryController.buscarInventario(id);

        if (inventario == null) {
            System.out.println("No se encontro el registro.");
            return;
        }

        mostrarInventario(inventario);

        System.out.print("Nuevo ID de pelicula: ");
        int idFilm = leerEntero();

        Film pelicula = filmController.buscarPelicula(idFilm);

        if (pelicula == null) {
            System.out.println("No se encontro la pelicula.");
            return;
        }

        System.out.print("Nuevo ID de tienda (1 o 2): ");
        int tienda = leerEntero();

        if (tienda != 1 && tienda != 2) {
            System.out.println("Tienda no valida.");
            return;
        }

        inventario.setFilm(pelicula);
        inventario.setStoreId(tienda);

        inventoryController.actualizarInventario(inventario);

        System.out.println("Inventario actualizado correctamente.");
    }

    private void eliminarInventario() throws SQLException {
        System.out.print("ID del inventario: ");
        int id = leerEntero();

        Inventory inventario = inventoryController.buscarInventario(id);

        if (inventario == null) {
            System.out.println("No se encontro el registro.");
            return;
        }

        inventoryController.eliminarInventario(id);

        System.out.println("Inventario eliminado correctamente.");
    }

    private void mostrarInventario(Inventory inventario) {
        System.out.println("\n===== DATOS DEL INVENTARIO =====");
        System.out.println("ID: " + inventario.getInventoryId());
        System.out.println("Pelicula: " + inventario.getFilm().getTitle());
        System.out.println("ID de tienda: " + inventario.getStoreId());
    }

    // ==============================
    // GESTION DE CLIENTES
    // ==============================

    private void menuClientes() {
        int opcion;

        do {
            System.out.println("\n===== GESTION DE CLIENTES =====");
            System.out.println("1. Listar clientes");
            System.out.println("2. Buscar cliente");
            System.out.println("3. Registrar cliente");
            System.out.println("4. Actualizar cliente");
            System.out.println("5. Desactivar cliente");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1: listarClientes(); break;
                    case 2: buscarCliente(); break;
                    case 3: registrarCliente(); break;
                    case 4: actualizarCliente(); break;
                    case 5: desactivarCliente(); break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private void listarClientes() throws SQLException {
        List<Customer> clientes = customerController.listar();

        System.out.println("\n===== LISTA DE CLIENTES =====");

        for (Customer cliente : clientes) {
            mostrarCliente(cliente);
        }

        System.out.println("Total de clientes: " + clientes.size());
    }

    private void buscarCliente() throws SQLException {
        System.out.print("ID del cliente: ");
        int id = leerEntero();

        Customer cliente = customerController.buscar(id);

        if (cliente != null) {
            mostrarCliente(cliente);
        } else {
            System.out.println("No se encontro el cliente.");
        }
    }

    private void registrarCliente() throws SQLException {
        Customer cliente = new Customer();

        System.out.print("ID de la tienda (1 o 2): ");
        int tienda = leerEntero();

        if (tienda != 1 && tienda != 2) {
            System.out.println("Tienda no valida.");
            return;
        }

        cliente.setStoreId(tienda);

        System.out.print("Nombre: ");
        cliente.setFirstName(teclado.nextLine());

        System.out.print("Apellido: ");
        cliente.setLastName(teclado.nextLine());

        System.out.print("Correo electronico: ");
        cliente.setEmail(teclado.nextLine());

        Address direccion = seleccionarDireccionCliente();

        if (direccion == null) {
            System.out.println("Registro cancelado: direccion no valida.");
            return;
        }

        cliente.setAddress(direccion);
        cliente.setActive(true);

        customerController.registrar(cliente);

        System.out.println("Cliente registrado. ID: " + cliente.getCustomerId());
    }

    private void actualizarCliente() throws SQLException {
        System.out.print("ID del cliente: ");
        int id = leerEntero();

        Customer cliente = customerController.buscar(id);

        if (cliente == null) {
            System.out.println("No se encontro el cliente.");
            return;
        }

        mostrarCliente(cliente);

        System.out.print("Nuevo ID de tienda (1 o 2): ");
        int tienda = leerEntero();

        if (tienda != 1 && tienda != 2) {
            System.out.println("Tienda no valida.");
            return;
        }

        cliente.setStoreId(tienda);

        System.out.print("Nuevo nombre: ");
        cliente.setFirstName(teclado.nextLine());

        System.out.print("Nuevo apellido: ");
        cliente.setLastName(teclado.nextLine());

        System.out.print("Nuevo correo electronico: ");
        cliente.setEmail(teclado.nextLine());

        System.out.println("Seleccione la nueva direccion:");

        Address direccion = seleccionarDireccionCliente();

        if (direccion == null) {
            System.out.println("Actualizacion cancelada.");
            return;
        }

        cliente.setAddress(direccion);

        customerController.actualizar(cliente);

        System.out.println("Cliente actualizado correctamente.");
    }

    private void desactivarCliente() throws SQLException {
        System.out.print("ID del cliente: ");
        int id = leerEntero();

        Customer cliente = customerController.buscar(id);

        if (cliente == null) {
            System.out.println("No se encontro el cliente.");
            return;
        }

        cliente.setActive(false);
        customerController.actualizar(cliente);

        System.out.println("Cliente desactivado correctamente.");
    }

    private Address seleccionarDireccionCliente() throws SQLException {
        List<Address> direcciones = addressController.listarDirecciones();

        System.out.println("\n===== DIRECCIONES DISPONIBLES =====");

        for (Address direccion : direcciones) {
            System.out.println("ID: " + direccion.getAddressId()
                    + " | Direccion: " + direccion.getAddress()
                    + " | Distrito: " + direccion.getDistrict());
        }

        System.out.print("Introduzca el ID de la direccion: ");
        int id = leerEntero();

        return addressController.buscarDireccion(id);
    }

    private void mostrarCliente(Customer cliente) {
        System.out.println("\n===== DATOS DEL CLIENTE =====");
        System.out.println("ID: " + cliente.getCustomerId());
        System.out.println("Nombre: " + cliente.getFirstName());
        System.out.println("Apellido: " + cliente.getLastName());
        System.out.println("Correo: " + cliente.getEmail());
        System.out.println("Tienda: " + cliente.getStoreId());

        if (cliente.getAddress() != null) {
            System.out.println("Direccion: "
                    + cliente.getAddress().getAddress());
        }
    }

    // ==============================
    // GESTION DE EMPLEADOS
    // ==============================

    private void menuEmpleados() {
        int opcion;

        do {
            System.out.println("\n===== GESTION DE EMPLEADOS =====");
            System.out.println("1. Listar empleados");
            System.out.println("2. Buscar empleado");
            System.out.println("3. Registrar empleado");
            System.out.println("4. Actualizar empleado");
            System.out.println("5. Desactivar empleado");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1: listarEmpleados(); break;
                    case 2: buscarEmpleado(); break;
                    case 3: registrarEmpleado(); break;
                    case 4: actualizarEmpleado(); break;
                    case 5: desactivarEmpleado(); break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private void listarEmpleados() throws SQLException {
        List<Staff> empleados = staffController.listar();

        System.out.println("\n===== LISTA DE EMPLEADOS =====");

        for (Staff empleado : empleados) {
            mostrarEmpleado(empleado);
        }

        System.out.println("Total de empleados: " + empleados.size());
    }

    private void buscarEmpleado() throws SQLException {
        System.out.print("ID del empleado: ");
        int id = leerEntero();

        Staff empleado = staffController.buscar(id);

        if (empleado != null) {
            mostrarEmpleado(empleado);
        } else {
            System.out.println("No se encontro el empleado.");
        }
    }

    private void registrarEmpleado() throws SQLException {
        Staff empleado = new Staff();

        System.out.print("Nombre: ");
        empleado.setFirstName(teclado.nextLine());

        System.out.print("Apellido: ");
        empleado.setLastName(teclado.nextLine());

        System.out.print("Correo electronico: ");
        empleado.setEmail(teclado.nextLine());

        System.out.print("ID de la tienda (1 o 2): ");
        int tienda = leerEntero();

        if (tienda != 1 && tienda != 2) {
            System.out.println("Tienda no valida.");
            return;
        }

        empleado.setStoreId(tienda);

        System.out.println("Seleccione la direccion del empleado:");
        Address direccion = seleccionarDireccionCliente();

        if (direccion == null) {
            System.out.println("Registro cancelado: direccion no valida.");
            return;
        }

        empleado.setAddress(direccion);

        System.out.print("Nombre de usuario: ");
        empleado.setUsername(teclado.nextLine());

        System.out.print("Contrasena de prueba: ");
        empleado.setPassword(teclado.nextLine());

        empleado.setActive(true);

        staffController.registrar(empleado);

        System.out.println("Empleado registrado correctamente.");
    }

    private void actualizarEmpleado() throws SQLException {
        System.out.print("ID del empleado: ");
        int id = leerEntero();

        Staff empleado = staffController.buscar(id);

        if (empleado == null) {
            System.out.println("No se encontro el empleado.");
            return;
        }

        mostrarEmpleado(empleado);

        System.out.print("Nuevo nombre: ");
        empleado.setFirstName(teclado.nextLine());

        System.out.print("Nuevo apellido: ");
        empleado.setLastName(teclado.nextLine());

        System.out.print("Nuevo correo electronico: ");
        empleado.setEmail(teclado.nextLine());

        System.out.print("Nuevo ID de tienda (1 o 2): ");
        int tienda = leerEntero();

        if (tienda != 1 && tienda != 2) {
            System.out.println("Tienda no valida.");
            return;
        }

        empleado.setStoreId(tienda);

        System.out.println("Seleccione la nueva direccion:");
        Address direccion = seleccionarDireccionCliente();

        if (direccion == null) {
            System.out.println("Actualizacion cancelada.");
            return;
        }

        empleado.setAddress(direccion);

        System.out.print("Nuevo nombre de usuario: ");
        empleado.setUsername(teclado.nextLine());

        System.out.print("Nueva contrasena de prueba: ");
        empleado.setPassword(teclado.nextLine());

        staffController.actualizar(empleado);

        System.out.println("Empleado actualizado correctamente.");
    }

    private void desactivarEmpleado() throws SQLException {
        System.out.print("ID del empleado: ");
        int id = leerEntero();

        Staff empleado = staffController.buscar(id);

        if (empleado == null) {
            System.out.println("No se encontro el empleado.");
            return;
        }

        staffController.desactivar(id);

        System.out.println("Empleado desactivado correctamente.");
    }

    private void mostrarEmpleado(Staff empleado) {
        System.out.println("\n===== DATOS DEL EMPLEADO =====");
        System.out.println("ID: " + empleado.getStaffId());
        System.out.println("Nombre: " + empleado.getFirstName());
        System.out.println("Apellido: " + empleado.getLastName());
        System.out.println("Correo: " + empleado.getEmail());
        System.out.println("Usuario: " + empleado.getUsername());
        System.out.println("Tienda: " + empleado.getStoreId());
        System.out.println("Estado: " + (empleado.isActive() ? "Activo" : "Inactivo"));

        if (empleado.getAddress() != null) {
            System.out.println("Direccion: "
                    + empleado.getAddress().getAddress());
        }
    }

    // ==============================
    // GESTION DE ALQUILERES
    // ==============================

    private void menuAlquileres() {
        int opcion;

        do {
            System.out.println("\n===== GESTION DE ALQUILERES =====");
            System.out.println("1. Listar alquileres");
            System.out.println("2. Buscar alquiler");
            System.out.println("3. Registrar alquiler");
            System.out.println("4. Actualizar alquiler");
            System.out.println("5. Registrar devolucion");
            System.out.println("6. Eliminar alquiler");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1: listarAlquileres(); break;
                    case 2: buscarAlquiler(); break;
                    case 3: registrarAlquiler(); break;
                    case 4: actualizarAlquiler(); break;
                    case 5: registrarDevolucion(); break;
                    case 6: eliminarAlquiler(); break;
                    case 0: break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private void listarAlquileres() throws SQLException {
        List<Rental> alquileres = rentalController.listar();

        System.out.println("\n===== LISTA DE ALQUILERES =====");

        for (Rental alquiler : alquileres) {
            mostrarAlquiler(alquiler);
        }

        System.out.println("Total de alquileres: " + alquileres.size());
    }

    private void buscarAlquiler() throws SQLException {
        System.out.print("ID del alquiler: ");
        int id = leerEntero();

        Rental alquiler = rentalController.buscar(id);

        if (alquiler == null) {
            System.out.println("No se encontro el alquiler.");
            return;
        }

        mostrarAlquiler(alquiler);
    }

    private void registrarAlquiler() throws SQLException {
        System.out.println("\n===== INVENTARIOS DISPONIBLES =====");

        List<Inventory> inventarios = inventoryController.listarInventario();

        for (Inventory inventario : inventarios) {
            System.out.println("ID: " + inventario.getInventoryId()
                    + " | Pelicula: " + inventario.getFilm().getTitle()
                    + " | Tienda: " + inventario.getStoreId());
        }

        System.out.print("ID del inventario: ");
        int idInventario = leerEntero();

        Inventory inventario = inventoryController.buscarInventario(idInventario);

        if (inventario == null) {
            System.out.println("No se encontro el inventario.");
            return;
        }

        System.out.println("\n===== CLIENTES DISPONIBLES =====");

        List<Customer> clientes = customerController.listar();

        for (Customer cliente : clientes) {
            System.out.println("ID: " + cliente.getCustomerId()
                    + " | Nombre: " + cliente.getFirstName()
                    + " " + cliente.getLastName());
        }

        System.out.print("ID del cliente: ");
        int idCliente = leerEntero();

        Customer cliente = customerController.buscar(idCliente);

        if (cliente == null) {
            System.out.println("No se encontro el cliente.");
            return;
        }

        if (!cliente.isActive()) {
            System.out.println("El cliente esta desactivado.");
            return;
        }

        System.out.println("\n===== EMPLEADOS DISPONIBLES =====");

        List<Staff> empleados = staffController.listar();

        for (Staff empleado : empleados) {
            System.out.println("ID: " + empleado.getStaffId()
                    + " | Nombre: " + empleado.getFirstName()
                    + " " + empleado.getLastName()
                    + " | Tienda: " + empleado.getStoreId());
        }

        System.out.print("ID del empleado: ");
        int idEmpleado = leerEntero();

        Staff empleado = staffController.buscar(idEmpleado);

        if (empleado == null) {
            System.out.println("No se encontro el empleado.");
            return;
        }

        if (!empleado.isActive()) {
            System.out.println("El empleado esta desactivado.");
            return;
        }

        Rental alquiler = new Rental();
        alquiler.setRentalDate(LocalDateTime.now());
        alquiler.setInventory(inventario);
        alquiler.setCustomer(cliente);
        alquiler.setStaffId(empleado.getStaffId());
        alquiler.setReturnDate(null);

        rentalController.registrar(alquiler);

        System.out.println("Alquiler registrado correctamente.");
        System.out.println("ID del alquiler: " + alquiler.getRentalId());
    }

    private void actualizarAlquiler() throws SQLException {
        System.out.print("ID del alquiler: ");
        int id = leerEntero();

        Rental alquiler = rentalController.buscar(id);

        if (alquiler == null) {
            System.out.println("No se encontro el alquiler.");
            return;
        }

        mostrarAlquiler(alquiler);

        System.out.print("Nuevo ID del inventario: ");
        int idInventario = leerEntero();

        Inventory inventario = inventoryController.buscarInventario(idInventario);

        if (inventario == null) {
            System.out.println("No se encontro el inventario.");
            return;
        }

        System.out.print("Nuevo ID del cliente: ");
        int idCliente = leerEntero();

        Customer cliente = customerController.buscar(idCliente);

        if (cliente == null) {
            System.out.println("No se encontro el cliente.");
            return;
        }

        System.out.print("Nuevo ID del empleado: ");
        int idEmpleado = leerEntero();

        Staff empleado = staffController.buscar(idEmpleado);

        if (empleado == null) {
            System.out.println("No se encontro el empleado.");
            return;
        }

        if (!empleado.isActive()) {
            System.out.println("El empleado esta desactivado.");
            return;
        }

        alquiler.setInventory(inventario);
        alquiler.setCustomer(cliente);
        alquiler.setStaffId(empleado.getStaffId());

        rentalController.actualizar(alquiler);

        System.out.println("Alquiler actualizado correctamente.");
    }

    private void registrarDevolucion() throws SQLException {
        System.out.print("ID del alquiler: ");
        int id = leerEntero();

        Rental alquiler = rentalController.buscar(id);

        if (alquiler == null) {
            System.out.println("No se encontro el alquiler.");
            return;
        }

        if (alquiler.getReturnDate() != null) {
            System.out.println("Este alquiler ya fue devuelto.");
            return;
        }

        alquiler.setReturnDate(LocalDateTime.now());

        rentalController.actualizar(alquiler);

        System.out.println("Devolucion registrada correctamente.");
        System.out.println("Fecha de devolucion: " + alquiler.getReturnDate());
    }

    private void eliminarAlquiler() throws SQLException {
        System.out.print("ID del alquiler: ");
        int id = leerEntero();

        Rental alquiler = rentalController.buscar(id);

        if (alquiler == null) {
            System.out.println("No se encontro el alquiler.");
            return;
        }

        System.out.println("Atencion: se intentara eliminar fisicamente el alquiler.");
        System.out.println("Si tiene pagos relacionados, MySQL puede impedirlo.");
        System.out.print("¿Desea continuar? (S/N): ");

        String respuesta = teclado.nextLine();

        if (!respuesta.equalsIgnoreCase("S")) {
            System.out.println("Operacion cancelada.");
            return;
        }

        rentalController.eliminar(id);

        System.out.println("Alquiler eliminado correctamente.");
    }

    private void mostrarAlquiler(Rental alquiler) {
        System.out.println("\n===== DATOS DEL ALQUILER =====");
        System.out.println("ID: " + alquiler.getRentalId());
        System.out.println("Pelicula: " + alquiler.getInventory().getFilm().getTitle());
        System.out.println("Inventario: " + alquiler.getInventory().getInventoryId());
        System.out.println("Cliente: " + alquiler.getCustomer().getFirstName()
                + " " + alquiler.getCustomer().getLastName());
        System.out.println("Empleado ID: " + alquiler.getStaffId());
        System.out.println("Fecha de alquiler: " + alquiler.getRentalDate());
        System.out.println("Fecha de devolucion: " + alquiler.getReturnDate());
    }

    // ==============================
    // REPORTES Y ESTADISTICAS
    // ==============================

    private void menuReportes() {
        int opcion;

        do {
            System.out.println("\n===== REPORTES Y ESTADISTICAS =====");
            System.out.println("1. Totales generales");
            System.out.println("2. Peliculas en inventario");
            System.out.println("3. Actores y sus peliculas");
            System.out.println("4. Alquileres por tienda y cliente");
            System.out.println("5. Pagos por tienda y cliente");
            System.out.println("6. Estadisticas generales de pagos");
            System.out.println("7. Antiguedad de alquileres pendientes");
            System.out.println("8. Alquileres por ciudad y pais");
            System.out.println("9. Pagos por ciudad y pais");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1: reportes.mostrarTotales(); break;
                case 2: reportes.mostrarPeliculasInventario(); break;
                case 3: reportes.mostrarActoresYPeliculas(); break;
                case 4: reportes.mostrarAlquileresPorTiendaYCliente(); break;
                case 5: reportes.mostrarPagosPorTiendaYCliente(); break;
                case 6: reportes.mostrarEstadisticasGenerales(); break;
                case 7: reportes.mostrarAntiguedadAlquileresPendientes(); break;
                case 8: reportes.mostrarAlquileresPorCiudadYPais(); break;
                case 9: reportes.mostrarPagosPorCiudadYPais(); break;
                case 0: break;
                default: System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(teclado.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Introduzca un numero valido: ");
            }
        }
    }
}

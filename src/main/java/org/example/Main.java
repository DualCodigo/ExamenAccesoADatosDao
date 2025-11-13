package org.example;

import org.example.Peliculas.Peli;
import org.example.Peliculas.PeliDAO;
import org.example.common.DataProvider;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PeliDAO dao = new PeliDAO(DataProvider.getDataSource());
        Scanner sc = new Scanner(System.in);

        boolean salir = false;
        while (!salir) {
            System.out.println("\n=== Gestor de Películas ===");
            System.out.println("1. Añadir película");
            System.out.println("2. Contar películas");
            System.out.println("3. Renombrar película");
            System.out.println("4. Listar todas las películas");
            System.out.println("5. Borrar película");
            System.out.println("0. Salir");

            int opcion = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcion) {
                    case 1 -> {
                        System.out.print("Título: ");
                        String titulo = sc.nextLine();
                        System.out.print("Género: ");
                        String genero = sc.nextLine();
                        System.out.print("Año: ");
                        int año = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Director: ");
                        String director = sc.nextLine();

                        validarDatos(titulo, genero, año, director);

                        Peli nueva = new Peli(null, titulo, genero, año, director);
                        dao.save(nueva);
                        System.out.println("Película añadida: " + nueva);
                    }
                    case 2 -> {
                        int total = dao.countPeliculas();
                        System.out.println("Total de películas: " + total);
                    }
                    case 3 -> {
                        System.out.print("ID de la película a renombrar: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nuevo título: ");
                        String nuevoTitulo = sc.nextLine();

                        if (nuevoTitulo.isBlank() || nuevoTitulo.equalsIgnoreCase("a")) {
                            throw new IllegalArgumentException("El nuevo título no es válido.");
                        }

                        if (dao.renamePeli(id, nuevoTitulo)) {
                            System.out.println("Película renombrada correctamente.");
                        } else {
                            System.out.println("No se encontró la película con ID " + id);
                        }
                    }
                    case 4 -> {
                        System.out.println("\nListado de películas:");
                        dao.findAll().forEach(System.out::println);
                    }
                    case 5 -> {
                        System.out.print("ID de la película a borrar: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        dao.findById(id).ifPresentOrElse(
                                peli -> {
                                    dao.delete(peli);
                                    System.out.println("Película borrada: " + peli);
                                },
                                () -> System.out.println("No se encontró la película con ID " + id)
                        );
                    }
                    case 0 -> {
                        salir = true;
                        System.out.println("Saliendo del gestor...");
                    }
                    default -> System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(" Error: " + e.getMessage());
            }
        }
    }
    private static void validarDatos(String titulo, String genero, int año, String director) {
        if (titulo == null || titulo.isBlank() || titulo.equalsIgnoreCase("a")) {
            throw new IllegalArgumentException("El título no es válido.");
        }
        if (genero == null || genero.isBlank() || genero.equalsIgnoreCase("a")) {
            throw new IllegalArgumentException("El género no es válido.");
        }
        if (año < 1888 || año > 2100) { // 1888 = primera película de la historia
            throw new IllegalArgumentException("El año no es válido.");
        }
        if (director == null || director.isBlank() || director.equalsIgnoreCase("a")) {
            throw new IllegalArgumentException("El director no es válido.");
        }
    }
}

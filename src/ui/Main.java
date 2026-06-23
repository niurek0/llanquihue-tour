package ui;

import data.GestorDatos;
import model.Tour;

import java.util.ArrayList;

/**
 * Clase Main: punto de entrada del programa.
 * Carga los tours desde el archivo, los muestra todos
 * y luego filtra según una condición específica.
 */
public class Main {

    public static void main(String[] args) {

        // ─────────────────────────────────────────────
        // PASO 1: Cargar los datos desde el archivo .txt
        // ─────────────────────────────────────────────
        GestorDatos gestor = new GestorDatos();
        ArrayList<Tour> listaTours = gestor.cargarTours("resources/tours.txt");

        // ─────────────────────────────────────────────
        // PASO 2: Recorrer y mostrar todos los tours
        // ─────────────────────────────────────────────
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║       CATÁLOGO COMPLETO DE TOURS         ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // Recorremos la lista con un bucle for-each
        for (Tour tour : listaTours) {
            System.out.println("  → " + tour);
        }

        System.out.println("\nTotal de tours cargados: " + listaTours.size());

        // ─────────────────────────────────────────────
        // PASO 3: Filtrar tours de tipo "gastronómico"
        // ─────────────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║    TOURS GASTRONÓMICOS (filtro por tipo) ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // Creamos una nueva lista para guardar los tours que cumplan la condición
        ArrayList<Tour> toursGastronomicos = new ArrayList<>();

        for (Tour tour : listaTours) {
            // Condición: el tipo del tour debe ser "gastronómico" (sin importar mayúsculas)
            if (tour.getTipo().equalsIgnoreCase("gastronómico")) {
                toursGastronomicos.add(tour);
            }
        }

        // Mostramos los resultados filtrados
        if (toursGastronomicos.isEmpty()) {
            System.out.println("  No se encontraron tours gastronómicos.");
        } else {
            for (Tour tour : toursGastronomicos) {
                System.out.println("  ★ " + tour.getNombre() + " | Duración: " + tour.getDuracionMinutos() + " min");
            }
        }

        // ─────────────────────────────────────────────
        // PASO 4: Filtrar tours con duración mayor a 120 minutos
        // ─────────────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   TOURS DE LARGA DURACIÓN (> 120 min)   ║");
        System.out.println("╚══════════════════════════════════════════╝");

        boolean hayResultados = false;

        for (Tour tour : listaTours) {
            // Condición: la duración debe ser mayor a 120 minutos
            if (tour.getDuracionMinutos() > 120) {
                System.out.println("  ⏱ " + tour.getNombre() + " (" + tour.getDuracionMinutos() + " min) - Tipo: " + tour.getTipo());
                hayResultados = true;
            }
        }

        if (!hayResultados) {
            System.out.println("  No se encontraron tours con más de 120 minutos.");
        }

        System.out.println("\n¡Programa finalizado con éxito!");
    }
}

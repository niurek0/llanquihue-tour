package data;

import model.Tour;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;


public class GestorDatos {

    //Lee el archivo .txt y retorna una lista de objetos Tour.

    public ArrayList<Tour> cargarTours(String rutaArchivo) {

        // Creamos la colección donde guardaremos los tours
        ArrayList<Tour> listaTours = new ArrayList<>();

        // Usaremos try-with-resources para abrir y leer el archivo de forma segura
        try (BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;

            // leemos el archivo linea x linea
            while ((linea = lector.readLine()) != null) {

                // Ignoramos líneas vacías
                if (linea.trim().isEmpty()) {
                    continue;
                }

                // Separamos los datos del archivo utilizando split con el seperador ";"
                String[] partes = linea.split(";");

                // Verificamos que la línea tenga exactamente 3 campos
                if (partes.length == 3) {
                    String nombre = partes[0].trim();
                    String tipo = partes[1].trim();
                    int duracion = Integer.parseInt(partes[2].trim()); // Convertimos texto a número entero

                    // Creamos el objeto Tour y lo agregamos a la lista
                    Tour tour = new Tour(nombre, tipo, duracion);
                    listaTours.add(tour);
                } else {
                    // Si la línea no tiene el formato correcto, avisamos y la saltamos
                    System.out.println("Línea con formato inválido (ignorada): " + linea);
                }
            }

        } catch (IOException e) {
            // Si no se puede leer el archivo, mostramos el error
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return listaTours;
    }
}

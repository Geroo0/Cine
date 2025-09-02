import java.util.Scanner;

class Cine {
    public static void main(String[] args) {
        Scanner op = new Scanner(System.in);

        String[] peliculas = new String[10];

        peliculas[0] = "Dumbo";
        peliculas[1] = "El Conjuro";
        peliculas[2] = "El Aro";
        peliculas[3] = "Scarface";
        peliculas[4] = "Cars";
        peliculas[5] = "Toy Story";
        peliculas[6] = "La Monja";
        peliculas[7] = "Wanted";
        peliculas[8] = "Transformers";
        peliculas[9] = "Crepusculo";

        int[][] datos;
        int[] sumaPuntuaciones = new int[10]; // suma total por película
        double[] promedio = new double[10];   // promedio por película

        int carnet;
        int cantidad;
        int puntuacion;

        System.out.println("Identifiquese con su carnet:");
        carnet = op.nextInt();

        System.out.println("Cuantas personas calificaran las peliculas?");
        cantidad = op.nextInt();

        datos = new int[cantidad][10];

        for (int i = 0; i < cantidad; i++) {
            System.out.println("Persona #" + (i + 1));
            for (int j = 0; j < 10; j++) {
                System.out.println("Ingrese la puntuacion para la pelicula: " + peliculas[j]);
                puntuacion = op.nextInt();
                datos[i][j] = puntuacion;
                sumaPuntuaciones[j] += puntuacion; // acumula puntuaciones
            }
        }

        // Calcular promedios
        for (int i = 0; i < 10; i++) {
            promedio[i] = (double) sumaPuntuaciones[i] / cantidad;
        }

        // Mostrar resultados
        System.out.println("\n--- Promedio de puntuaciones por película ---");
        for (int i = 0; i < 10; i++) {
            System.out.println(peliculas[i] + ": " + promedio[i]);
        }

        // Determinar la mejor película
        double mejorPromedio = promedio[0];
        int indiceMejor = 0;

        for (int i = 1; i < 10; i++) {
            if (promedio[i] > mejorPromedio) {
                mejorPromedio = promedio[i];
                indiceMejor = i;
            }
        }

        System.out.println("\nLa mejor película según las puntuaciones es: " + peliculas[indiceMejor] + " con un promedio de " + mejorPromedio);
    }
}
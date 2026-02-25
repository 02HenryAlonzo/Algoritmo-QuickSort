package AlgoritmoQuickSort;

import java.util.Arrays;
import java.util.Random;

public class QuickSort {

    // ════════════════════════════════════════════════
    // QUICK SORT CLÁSICO (pivote = último elemento)
    // ════════════════════════════════════════════════

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {

        int pivot = arr[high]; // último elemento como pivote
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // ════════════════════════════════════════════════
    // GENERADORES DE ESCENARIOS
    // ════════════════════════════════════════════════

    public static int[] generarAleatorio(int n) {
        Random rand = new Random(42);
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(n * 10);
        }
        return arr;
    }

    public static int[] generarOrdenado(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i;
        }
        return arr;
    }

    public static int[] generarInverso(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = n - i;
        }
        return arr;
    }

    public static int[] generarRepetidos(int n) {
        Random rand = new Random(42);
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(5);
        }
        return arr;
    }

    // ════════════════════════════════════════════════
    // MEDICIÓN DE TIEMPO (promedio)
    // ════════════════════════════════════════════════

    public static double medirPromedio(int[] original, int repeticiones) {

        double total = 0;

        for (int r = 0; r < repeticiones; r++) {
            int[] copia = Arrays.copyOf(original, original.length);

            long inicio = System.nanoTime();
            quickSort(copia, 0, copia.length - 1);
            long fin = System.nanoTime();

            total += (fin - inicio) / 1_000_000.0; // ms
        }

        return total / repeticiones;
    }

    // ════════════════════════════════════════════════
    // VERIFICACIÓN
    // ════════════════════════════════════════════════

    public static boolean estaOrdenado(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) return false;
        }
        return true;
    }

    // ════════════════════════════════════════════════
    // MAIN
    // ════════════════════════════════════════════════

    public static void main(String[] args) {

        int[] tamanios = {100, 1000, 5000, 10000};
        String[] escenarios = {"Aleatorio", "Ordenado", "Inverso", "Repetidos"};
        int repeticiones = 3;

        System.out.println("================================================================");
        System.out.println("        QUICKSORT CLÁSICO — Tiempo promedio (ms)");
        System.out.println("================================================================");
        System.out.printf("%-15s %10s %10s %10s %10s%n",
                "Escenario", "N=100", "N=1000", "N=5000", "N=10000");
        System.out.println("----------------------------------------------------------------");

        for (String esc : escenarios) {

            System.out.printf("%-15s", esc);

            for (int n : tamanios) {

                int[] arreglo = switch (esc) {
                    case "Aleatorio" -> generarAleatorio(n);
                    case "Ordenado"  -> generarOrdenado(n);
                    case "Inverso"   -> generarInverso(n);
                    case "Repetidos" -> generarRepetidos(n);
                    default          -> new int[0];
                };

                double promedio = medirPromedio(arreglo, repeticiones);
                System.out.printf(" %10.4f", promedio);
            }

            System.out.println();
        }

        System.out.println("================================================================");
        System.out.println("(Promedio de 3 ejecuciones por celda)");
        System.out.println();

        // Prueba de correctitud
        int[] test = {9, 4, 2, 7, 1, 6, 3, 8, 5};
        System.out.println("Prueba antes  : " + Arrays.toString(test));
        quickSort(test, 0, test.length - 1);
        System.out.println("Prueba después: " + Arrays.toString(test));
        System.out.println("¿Ordenado correctamente? → " + (estaOrdenado(test) ? "Sí" : "No"));
    }
}

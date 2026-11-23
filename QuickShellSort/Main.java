import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] arregloOriginal = {6, 10, 14, 11,20, 100, 1, 5, 8, 3, 2, 7, 4};
        int opcion;

        do {
            System.out.println("\n=== METODOS DE ORDENAMIENTO ===");
            System.out.println("1) Quicksort");
            System.out.println("2) Shellsort");
            System.out.println("0) Salir");
            System.out.print("Selecciona una opcion: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Entrada invalida. Ingresa un numero (1, 2 o 0): ");
                scanner.next();
            }
            opcion = scanner.nextInt();

            // Copiamos el arreglo original para no modificarlo entre ejecuciones
            int[] copia = arregloOriginal.clone();

            switch (opcion) {
                case 1:
                    System.out.println("\nArreglo original:");
                    QuickSort.imprimirArreglo(copia);

                    QuickSort.ordenar(copia, 0, copia.length - 1);

                    System.out.println("Arreglo ordenado con Quicksort:");
                    QuickSort.imprimirArreglo(copia);
                    break;

                case 2:
                    System.out.println("\nArreglo original:");
                    ShellSort.imprimirArreglo(copia);

                    ShellSort.ordenar(copia);

                    System.out.println("Arreglo ordenado con Shellsort:");
                    ShellSort.imprimirArreglo(copia);
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida. Intenta de nuevo.");
                    break;
            }
        } while (opcion != 0);

        scanner.close();
    }
}
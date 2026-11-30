import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int[] calificaciones = {78, 92, 65, 88, 95, 70};
        int[] folios = {102, 115, 128, 140, 156, 173, 190, 205};

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENU DE BUSQUEDA ===");
            System.out.println("1) Busqueda Secuencial");
            System.out.println("2) Busqueda Binaria");
            System.out.println("0) Salir");
            System.out.print("Elige una opcion: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Entrada invalida. Ingresa un numero: ");
                scanner.next();
            }
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Arreglo (calificaciones): " + Arrays.toString(calificaciones));
                    System.out.print("Ingresa la clave a buscar: ");
                    int claveSec = scanner.nextInt();
                    int idxSec = PracticaBusquedaSecuencial.busquedaSecuencial(calificaciones, claveSec);
                    mostrarResultado(claveSec, idxSec);
                    break;

                case 2:
                    System.out.println("Arreglo ordenado (folios): " + Arrays.toString(folios));
                    System.out.print("Ingresa la clave a buscar: ");
                    int claveBin = scanner.nextInt();
                    int idxBin = PracticaBusquedaBinaria.busquedaBinaria(folios, claveBin);
                    mostrarResultado(claveBin, idxBin);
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

    private static void mostrarResultado(int clave, int indice) {
        if (indice != -1) {
            System.out.println("Clave " + clave + " encontrada en el indice: " + indice);
        } else {
            System.out.println("Clave " + clave + " no encontrada (resultado: -1).");
        }
    }
}
public class PracticaBusquedaBinaria {

    public static int busquedaBinaria(int[] arr, int clave) {
        int izq = 0;
        int der = arr.length - 1;

        while (izq <= der) {
            int mid = izq + (der - izq) / 2;

            if (arr[mid] == clave) {
                return mid;
            } else if (arr[mid] < clave) {
                izq = mid + 1;
            } else {
                der = mid - 1;
            }
        }

        return -1;
    }
}
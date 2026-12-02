public class PracticaBusquedaSecuencial {

    public static int busquedaSecuencial(int[] arr, int clave) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == clave) {
                return i;
            }
        }

        return -1;
    }
}
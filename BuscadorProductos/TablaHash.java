public class TablaHash {
    private final int TAM = 15013;
    private Producto[] tabla;
    private int totalElementos;
    private int totalColisiones;

    public TablaHash() {
        tabla = new Producto[TAM];
        totalElementos = 0;
        totalColisiones = 0;
    }

    public int funcionHash(int codigo) {
        return Math.abs(codigo) % TAM;
    }

    public void insertar(Producto p) {
        if (totalElementos >= TAM) {
            System.out.println("Error: La tabla hash esta llena.");
            return;
        }

        int indice = funcionHash(p.getCodigo());
        while (tabla[indice] != null) {
            totalColisiones++;
            indice = (indice + 1) % TAM;
        }

        tabla[indice] = p;
        totalElementos++;
    }

    public Producto buscar(int codigo) {
        int indice = funcionHash(codigo);
        int intentos = 0;

        while (tabla[indice] != null && intentos < TAM) {
            if (tabla[indice].getCodigo() == codigo) {
                return tabla[indice];
            }
            indice = (indice + 1) % TAM;
            intentos++;
        }

        return null;
    }

    public int getTam() {
        return TAM;
    }

    public int getTotalElementos() {
        return totalElementos;
    }

    public int getTotalColisiones() {
        return totalColisiones;
    }
}
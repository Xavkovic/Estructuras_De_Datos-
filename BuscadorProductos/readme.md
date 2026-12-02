# Sistema De Busqueda De Productos
## 1. Lenguaje de Programación Utilizado
- **Java** (Es obligatorio **tener instalado el Java JDK** en tu equipo para poder compilar y ejecutar el programa).

## 2. Requisitos Previos
Asegúrate de tener instalado el Java JDK. Puedes verificarlo abriendo una terminal (CMD o PowerShell) y ejecutando:
```bash
java -version
```

## 3. Pasos para Compilar y Ejecutar
Sigue estos pasos en la terminal:

1. Ubícate dentro de la carpeta que contiene los archivos fuente:
   ```bash
   cd /BuscadorProductos
   ```
2. Compila todos los archivos del proyecto:
   ```bash
   javac *.java
   ```
3. Ejecuta el programa principal con su respectivo paquete:
   ```bash
   java Main
   ```

## 4. Ejemplo de Prueba y Salida por Consola
Al ejecutar el programa, obtendrás la siguiente salida:
```text
D:\Estructuras De Datos\BuscadorProductos>java Main

=== MINI-BUSCADOR DE PRODUCTOS ===
1. Cargar 10,000 productos de prueba
2. Ver los primeros 15 productos (para ver codigos de ejemplo)
3. Buscar producto (Duelo de Velocidad)
4. Ver estadisticas de la Tabla Hash
5. Salir
Elige una opcion: 1
Se cargaron 10,000 productos correctamente!
Ultimo codigo generado: 30000

=== MINI-BUSCADOR DE PRODUCTOS ===
1. Cargar 10,000 productos de prueba
2. Ver los primeros 15 productos (para ver codigos de ejemplo)
3. Buscar producto (Duelo de Velocidad)
4. Ver estadisticas de la Tabla Hash
5. Salir
Elige una opcion: 2

--- PRIMEROS 15 PRODUCTOS ---
Producto [Codigo=1, Nombre=Producto #1, Precio=$15.0]
Producto [Codigo=3, Nombre=Producto #2, Precio=$15.25]
Producto [Codigo=6, Nombre=Producto #3, Precio=$15.5]
Producto [Codigo=10, Nombre=Producto #4, Precio=$15.75]
Producto [Codigo=15, Nombre=Producto #5, Precio=$16.0]
Producto [Codigo=16, Nombre=Producto #6, Precio=$16.25]
Producto [Codigo=18, Nombre=Producto #7, Precio=$16.5]
Producto [Codigo=21, Nombre=Producto #8, Precio=$16.75]
Producto [Codigo=25, Nombre=Producto #9, Precio=$17.0]
Producto [Codigo=30, Nombre=Producto #10, Precio=$17.25]
Producto [Codigo=31, Nombre=Producto #11, Precio=$17.5]
Producto [Codigo=33, Nombre=Producto #12, Precio=$17.75]
Producto [Codigo=36, Nombre=Producto #13, Precio=$18.0]
Producto [Codigo=40, Nombre=Producto #14, Precio=$18.25]
Producto [Codigo=45, Nombre=Producto #15, Precio=$18.5]

=== MINI-BUSCADOR DE PRODUCTOS ===
1. Cargar 10,000 productos de prueba
2. Ver los primeros 15 productos (para ver codigos de ejemplo)
3. Buscar producto (Duelo de Velocidad)
4. Ver estadisticas de la Tabla Hash
5. Salir
Elige una opcion: 3
Ingresa el codigo a buscar (ej. 30000 o 99999): 7231

--- RESULTADOS DEL DUELO ---
Encontrado: Producto [Codigo=7231, Nombre=Producto #2411, Precio=$617.5]
Indice inicial en Tabla Hash: [7231]
Tiempo Secuencial : 95200 ns
Tiempo Binaria    : 2000 ns
Tiempo Tabla Hash : 2800 ns

=== MINI-BUSCADOR DE PRODUCTOS ===
1. Cargar 10,000 productos de prueba
2. Ver los primeros 15 productos (para ver codigos de ejemplo)
3. Buscar producto (Duelo de Velocidad)
4. Ver estadisticas de la Tabla Hash
5. Salir
Elige una opcion: 3
Ingresa el codigo a buscar (ej. 30000 o 99999): 6232

--- RESULTADOS DEL DUELO ---
Producto NO encontrado.
Tiempo Secuencial : 371800 ns
Tiempo Binaria    : 1600 ns
Tiempo Tabla Hash : 1400 ns
```

## 5. Desarrolladores
**By:** Xavier Adair Gutierrez Rivera, David Domínguez López 

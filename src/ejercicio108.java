public class ejercicio108 {
    static void main(String[] args) {
        int[][] matriz = {
                {4, 7, -5, 4, 9},
                {0, 3, -2, 6, -2},
                {1, 2, 4, 1, 1},
                {6, 1, 0, 3, -4}
        };

        int suma = sumarNoDiagonal(matriz);

        System.out.println("La suma de los elementos que no pertenecen a la diagonal principal es: " + suma);
    }

    public static int sumarNoDiagonal(int[][] matriz) {
        int suma = 0;
        int filas = matriz.length;
        int columnas = matriz[0].length;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (i != j) { // Verifica si no es un elemento de la diagonal principal
                    suma += matriz[i][j];
                }
            }
        }

        return suma;
    }
}

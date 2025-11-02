public class ejercicio109 {
    static void main(String[] args) {
        int[][] matriz = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9},
                {10, 11, 12}
        };

        // Imprimir la matriz antes del intercambio
        System.out.println("Matriz antes del intercambio:");
        imprimirMatriz(matriz);

        // Intercambiar la penúltima y última fila
        intercambiarFilas(matriz);

        // Imprimir la matriz después del intercambio
        System.out.println("\nMatriz después del intercambio:");
        imprimirMatriz(matriz);
    }

    public static void intercambiarFilas(int[][] matriz) {
        int filas = matriz.length;

        // Verificar que haya al menos dos filas
        if (filas < 2) {
            System.out.println("La matriz debe tener al menos dos filas.");
            return;
        }

        // Intercambiar la penúltima y última fila
        int[] temp = matriz[filas - 2];
        matriz[filas - 2] = matriz[filas - 1];
        matriz[filas - 1] = temp;
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int elemento : fila) {
                System.out.print(elemento + " ");
            }
            System.out.println();
        }
    }
}

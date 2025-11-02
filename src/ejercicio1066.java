public class ejercicio1066 {
    static void main(String[] args) {
        int[][] Tercero = new int[3][12];

        // Llenar el arreglo
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 12; j++) {
                Tercero[i][j] = i + j + 1;
            }
        }

        // Imprimir elementos específicos
        for (int i = 0; i < 3; i++) {
            int j = 2;
            while (j < 12) {
                System.out.println(i + " " + j + " " + Tercero[i][j]);
                j += 3;
            }
        }
    }
}

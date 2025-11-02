import java.util.Scanner;

public class ejercicio103_1 {



        public static void main(String[] args) {
            int[] Primero = new int[10];
            Scanner entrada = new Scanner(System.in);

            // Llenar el arreglo
            for (int i = 0; i < 10; i++) {
                Primero[i] = i + 3;
            }

            // Solicitar entradas
            System.out.println("Introduce el índice inicial (j): ");
            int j = entrada.nextInt();

            System.out.println("Introduce el índice final (k): ");
            int k = entrada.nextInt();

            // Validación de índices
            if (j < 0 || k >= Primero.length || j > k) {
                System.out.println("Índices no válidos. Asegúrate de que 0 <= j <= k < 10");
                return;
            }

            // Imprimir los elementos entre j y k
            for (int i = j; i <= k; i++) {
                System.out.println(Primero[i]);
            }
        }
    }


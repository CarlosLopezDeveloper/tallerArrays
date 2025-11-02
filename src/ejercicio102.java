import java.util.Scanner;

public class ejercicio102 {
    static void main(String[] args) {
        int Segundo[] = new int[7];
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduce el elemento :");
        int k = entrada.nextInt();
        if (k > 7 || k < 3) {
            System.out.println("Introduce un número entre 3 y 7.");
            return;
        }

        for(int i=3; i<=k;i++){
            System.out.println("Introduce el elemento " + i + ": ");
            Segundo[i] = entrada.nextInt();
        }

        int j= 4;
        System.out.println("Elemento en posición " + k + ": " + Segundo[k]);
        System.out.println("Elemento en posición " + (j + 1) + ": " + Segundo[j + 1]);
    }
}
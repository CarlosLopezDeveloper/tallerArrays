import java.util.Scanner;

public class ejercicio103 {
    static void main(String[] args) {
        int Primero[] = new int[10];
        Scanner entrada = new Scanner(System.in);
        for(int i= 0; i<10;i++){
            Primero[i] = i + 3;
        }

            System.out.println("Digite el Valor de j");
            int j = entrada.nextInt();

            System.out.println("Digite el Valor de k");
            int k = entrada.nextInt();

            for(int i= j; i<=k;i++) {
                System.out.println(Primero[i]);
            }


        }

    }

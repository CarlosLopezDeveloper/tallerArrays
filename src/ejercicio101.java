import java.util.Scanner;

public class ejercicio101 {
    int i,j,k;
    int Primero[] = new int[21];
    int Segundo[] = new int[21];
    int Tercero[][] = new int[7][8];
    Scanner entrada = new Scanner(System.in);

    static void main(String[] args) {
        int [] Primero = new int[21];
        Scanner entrada = new Scanner(System.in);

        for (int i=1; i<=6; i++){
            System.out.println("Introduce el elemento " + i + ": ");
            Primero[i] = entrada.nextInt();

        }

        for(int i= 3; i >0; i--)
            System.out.print(Primero[2*i] + " ");

    }
}

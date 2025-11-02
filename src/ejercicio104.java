import java.util.Scanner;

public class ejercicio104 {
    static void main(String[] args) {
        int Primero[] = new int[12];
        int Segundo[] = new int[21];
        Scanner entrada = new Scanner(System.in);
        for(int i= 0; i<12;i++){
            System.out.println("Digite el Valor inicial");
            Primero[i] = entrada.nextInt();
        for(int j=0; j<6;j++) {
            Segundo[j] = Primero[2 * j] + j;
            for (int k=3; k<=7;k++)
                System.out.println(Primero [k+1] + "  "+ Segundo [k-1] );



        }


    }
    }
}
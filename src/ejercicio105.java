import java.util.Scanner;

public class ejercicio105 {
    static void main(String[] args) {
        int Primero [] = new int[21];

        Scanner entrada = new Scanner(System.in);
        for (int j= 0; j<7; j++){
            System.out.println("Digite el Valor de j");
            Primero [j] = entrada.nextInt();
            {
                int i = 0,k;
                while ((i<6) && (Primero [i]< Primero [i+1] )){
                    i++;

            }
            for (k = 0; k <= i+1 && k< Primero.length;k++ )
                System.out.println(Primero [k] );
        }

    }

    }
}
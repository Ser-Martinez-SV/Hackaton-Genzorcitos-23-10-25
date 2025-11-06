// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int n = 5;
        int[][] matriz = new int[n][n];
        int sumaDiagonalPrincipal = 0;
        int sumaDiagonalSecundaria = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = random.nextInt();
            }
        }
        System.out.println("matriz 5x5: ");
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        for (int i = 0; i < n; i++) {
            sumaDiagonalPrincipal += matriz[i][i];

            sumaDiagonalSecundaria += matriz[i][n - 1 - i];
        }

        System.out.println("\nSuma diagonal principal: " + sumaDiagonalPrincipal);
        System.out.println("Suma diagonal secundaria: " + sumaDiagonalSecundaria);
    }
}
// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int[][] matriz = new int[6][6];
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                matriz[i][j] = random.nextInt(9);
            }
        }
        System.out.println("matriz: ");
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\nTriángulo superior derecho:");
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                if (j >= i) {
                    System.out.print(matriz[i][j] + " ");
                } else {
                    System.out.print("  "); // espacios para mantener forma triangular
                }
            }
            System.out.println();
        }
    }
}
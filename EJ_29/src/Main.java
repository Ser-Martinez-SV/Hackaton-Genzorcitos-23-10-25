// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        int[][] matriz = new int[4][4];
        int num = 1;

        // Rellenar matriz del 1 al 16
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = num++;
            }
        }
        for (int i = 0; i < matriz.length ; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.printf("%-4d", matriz[i][j]);
            }
            System.out.println(" ");
        }


        for (int i = 0; i < matriz.length / 2; i++) {
            int[] temp = matriz[i];
            matriz[i] = matriz[matriz.length - 1 - i];
            matriz[matriz.length - 1 - i] = temp;
        }

        // Mostrar la matriz resultante
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%-4d", matriz[i][j]);
            }
            System.out.println();
        }
    }
}

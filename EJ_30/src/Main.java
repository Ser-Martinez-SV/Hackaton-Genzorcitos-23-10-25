import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[][] matriz = new int[5][5];
        Random ran = new Random();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++)
                matriz[i][j] = ran.nextInt(2);
        }

        System.out.println("Esta es la primera matriz jiji, con numeros generados al azar jiji, Akkari te quiero <3");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.printf("%-4d", matriz[i][j]);
            }
            System.out.println(" ");
        }

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++)
                if (matriz[i][j] == 0) {
                    matriz[i][j] = 1;
                } else {
                    matriz[i][j] = 0;
                }
        }
        System.out.println("Esta es la SEGUNDA matriz jiji, con numeros generados al azar jiji, Akkari te quiero <3");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.printf("%-4d", matriz[i][j]);
            }
            System.out.println(" ");
        }
    }
}

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[][] matriz = new int[4][4];
        int suma_f;
        for (int i = 0; i < matriz.length; i++) {
            suma_f = 0;
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = (int) (Math.random() * 9 + 1);
                suma_f += matriz[i][j];
            }
            System.out.println("La suma de la fila " + (i+1) + " es " + suma_f);
        }
        int suma_c;
        for (int i = 0; i < matriz.length; i++) {
            suma_c = 0;
            for (int j = 0; j < matriz[i].length; j++) {
                suma_c += matriz[j][i];
            }
            System.out.println("La suma de la columna " + (i+1) + " es " + suma_c);
        }
        System.out.println(Arrays.deepToString(matriz));

    }
}
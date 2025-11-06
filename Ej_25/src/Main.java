import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[][] matriz = new String[5][5];
        int x = (int) (Math.random() * 5);
        int y = (int) (Math.random() * 5);
        for (int i = 0; i < matriz.length; i++) {
            for (int l = 0; l < matriz.length; l++) {
                matriz[i][l] = "*";
            }
        }
        matriz[x][y] = "X";
        for (int i = x - 1; i < x + 2; i++) {
            for (int l = y - 1; l < y + 2; l++) {
                if (i >= 0 && i < matriz.length && l >= 0 && l < matriz[0].length){
                    if (matriz[i][l].contains("*")){
                        matriz[i][l] = " ";
                    }
                }
            }
        }




        for (int r = 0; r < matriz.length; r++) {
            for (int t = 0; t < matriz.length; t++) {
                System.out.print(matriz[r][t] + " ");
            }
            System.out.println();
        }
    }
}
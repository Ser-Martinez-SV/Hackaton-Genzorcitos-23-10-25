import java.util.Random;

public class Main {
    public static void main(String[] args){
        Random ale = new Random();
        char[][]tablero= new char[5][5];
        int filaAle = ale.nextInt(5);
        int columAle = ale.nextInt(5);

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = '_';
            }
        }
        tablero[filaAle][columAle] = 'X';
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }
}
import java.util.Random;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        String [][] tablero = new String[6][6];
        Random ran = new Random();
        String enemigo = "E";

        for (int fila = 0; fila < tablero.length; fila++) {
            for (int columna = 0; columna < tablero.length; columna++) {
                tablero[fila][columna] = "*";
            }
        }
        for (int contador = 0; contador < 5; contador++) {
            int filaAle = ran.nextInt(6);0
0123
            123
            123
            123
            123
            123
            123
            123
            123
            123
            int columnaAle = ran.nextInt(6);
            tablero[filaAle][columnaAle] = enemigo;
        }
        for (int fila = 0; fila < tablero.length; fila++) {
            for (int columna = 0; columna < tablero.length; columna++) {
                System.out.print(tablero[fila][columna]);

            }
            System.out.println("");

        }
    }
}
import java.util.Scanner;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        String[][] matriz = new String[5][5];
        String jugador = "j";
        char respuesta;
        int filajugador = 2;
        int columnajugador = 2;

        Scanner sc = new Scanner(System.in);

        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz.length; columna++) {
                matriz[fila][columna] = "*";
            }
        }
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz.length; columna++) {
                System.out.print(matriz[fila][columna]);
                matriz[filajugador][columnajugador] = jugador;
            }
            System.out.println("");
        }

        System.out.println("Hacia donde te quieres mover : w , a , s , d");
        System.out.println("Ingrese una direccion: ");
        respuesta = sc.next().charAt(0);

        if (respuesta == 'w') {
            filajugador--;
        }
        if (respuesta == 'a') {
            columnajugador--;
        }
        if (respuesta == 's') {
            filajugador++;
        }
        if (respuesta == 'd') {
            columnajugador--;
        }

        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz.length; columna++) {
                matriz[fila][columna] = "*";
            }
        }

        matriz[filajugador][columnajugador] = jugador;


        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz.length; columna++) {
                System.out.print(matriz[fila][columna]);

            }
            System.out.println("");

        }
    }

        }



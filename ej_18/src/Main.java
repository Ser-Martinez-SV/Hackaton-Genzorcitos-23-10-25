// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int[] jugador1 = new int[6];
        int[] jugador2 = new int[6];
        int puntos_jugador1 = 0, puntos_jugador2 = 0;
        for (int i = 0; i < 6; i++) {
            jugador1[i] = random.nextInt(6)+1;
            jugador2[i] = random.nextInt(6)+1;
        }
        System.out.println("jugador 1: ");
        for (int num : jugador1) System.out.println(num + " ");
        System.out.println();

        System.out.println("jugador 2: ");
        for (int num : jugador2) System.out.println(num + " ");
        System.out.println();

        for (int i = 0; i < 6; i++){
            if (jugador1[i]>jugador2[i]) {
                System.out.println("ronda " + (i + 1) + "jugador 1 gana");
                puntos_jugador1++;
            } else if (jugador2[i]>jugador1[i]) {
                System.out.println("ronda " + (i + 1) + "jugador 2 gana");
                puntos_jugador2++;
            } else {
                System.out.println("ronda " + (i + 1) + " empate");
            }
        }
        System.out.println("\nResultado final:");
        System.out.println("Jugador 1: " + puntos_jugador1 + " rondas ganadas");
        System.out.println("Jugador 2: " + puntos_jugador2 + " rondas ganadas");

        if (puntos_jugador1 > puntos_jugador2)
            System.out.println("Jugador 1 gana la partida");
        else if (puntos_jugador2 > puntos_jugador1)
            System.out.println("Jugador 2 gana la partida");
        else
            System.out.println("Empate total");
    }
}

import java.util.Random;
import java.util.Scanner;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        int[] numero = new int[10];

        Scanner sc = new Scanner(System.in);
        Random ran = new Random();

        for (int i = 0; i < numero.length; i++) {
            numero[i] = ran.nextInt(10) + 1;
        }
        boolean encontrado = false;
        for (int j = 0; j < numero.length; j++) {
            for (int l = j + 1; l < numero.length; l++) {
                if (numero[j] == numero[l]) {
                    System.out.println("El numero/s que se repiten es: " + numero[j]);
                    encontrado = true;
                }
            }
        }
        if (encontrado == false) {
            System.out.println("No hay numeros repetidos");
        }
    }
}




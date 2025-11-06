// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your c
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Escirbe una palabra: ");
        String palabra = sc.nextLine();
        //convertir palabra en matriz
        char[] letras = palabra.toCharArray();
        System.out.println("Códigos ASCII de cada letra:");
        for (int i = 0; i < letras.length; i++) {
            // Convertimos el carácter a su valor ascii
            int codigoAscii = (int) letras[i];
            System.out.println(letras[i] + " -> " + codigoAscii);
        }
    }
}
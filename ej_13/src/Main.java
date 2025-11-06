import java.util.Scanner;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("dame una palabra");
        String palabra = sc.nextLine();

        String minuscula = palabra.toLowerCase();
        int cont = 0;
        char[] letras = minuscula.toCharArray();
        for (int i = 0; i < letras.length; i++) {
            if (letras[i]=='a'|| letras[i]=='e'||letras[i]=='i'|| letras[i]=='0'||letras[i]=='u'){
                cont = cont + 1;
            }
        }
        System.out.println("tu palabra tiene: " + cont + " vocales");
    }
}
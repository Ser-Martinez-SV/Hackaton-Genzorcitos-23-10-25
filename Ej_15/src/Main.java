import java.util.Arrays;
import java.util.Scanner;

// Press Shift twice to open the Search Everywhere dialog and type show whitespaces,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] palabra ={'J','A','V','A'};
        char[] progreso = {'_','_','_','_'};



        for (int vidas = 5; vidas > 0;) {
            System.out.println("dime 1 letra");
            String respuesta = sc.nextLine();
            char letra= respuesta.charAt(0);
            for (int j = 0; j < palabra.length; j++) {
                if (letra == palabra[j]){
                    progreso[j] = letra;
                }
            }

            System.out.println(progreso);
            if (Arrays.equals(palabra,progreso)){
                break;
            }
            vidas--;
            System.out.println("Te quedan " + vidas + " vidas ");
        }
    }
}
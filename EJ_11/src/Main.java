import java.lang.reflect.Array;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
     int[] array = new int[15];
     array[0] = 0;
     array[1] = 1;
        for (int i = 2; i < array.length; i++) {
            array[i] = array[i-1] + array[i-2];
        }
        System.out.println("Secuencia de fibonacci => ");
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
}
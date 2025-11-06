// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
    int[] valores = {2,3,4,5,6,7};
    int producto = 1;
    for (int v : valores){
        producto = producto * v;
    }

        for (int i = 0; i < valores.length; i++) {
            System.out.println(valores[i]);
        }
        System.out.println(" ");
        System.out.println("El resultado es = " + producto);
    }
}

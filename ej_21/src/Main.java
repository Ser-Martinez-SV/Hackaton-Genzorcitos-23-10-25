public class Main {
    public static void main(String[] args){
        int[][]tablero= new int[5][5];

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j]=0;
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }

}
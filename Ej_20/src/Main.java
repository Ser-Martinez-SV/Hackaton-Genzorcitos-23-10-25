import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] nums = new int[6];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = (int) (Math.random() * 5 + 1);
        }
        int aux = 0;
        int cont = 0;
        while (cont < 6){
            for (int i = 0; i < nums.length - 1; i++) {
                if(nums[i] >= nums[i + 1]){
                    cont ++;
                }else{
                    cont = 0;
                    aux = nums[i];
                    nums[i] = nums[i + 1];
                    nums[i + 1] = aux;
                }
            }
        }
        System.out.println(Arrays.toString(nums));

    }
}
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] nums = new int[15];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = (int) (Math.random() * 5 + 1);
        }
        int num = nums[0];
        int racha = 1;
        int max_racha = 1;
        for (int l = 0; l < nums.length - 1; l++) {
            if (nums[l] == nums[l+1]){
                racha ++;
            }else{
                racha = 1;
            }
            if (racha > max_racha){
                max_racha = racha;
                num = nums[l];
            }
        }
        System.out.println(Arrays.toString(nums));
        System.out.println(max_racha);
        System.out.println(num);
    }
}
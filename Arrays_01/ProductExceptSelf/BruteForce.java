package Arrays_01.ProductExceptSelf;

import java.util.Arrays;

public class BruteForce {
    public static int[] productExceptSelf(int nums[]){
        int n=nums.length;
        int result[]=new int[n];
        for(int i=0;i<nums.length;i++){
            int product=1;
            for(int j=0;j<nums.length;j++){
                if(i != j){
                    product=product*nums[j];
                }
            }
            result[i]=product;
        }
        return result;
    }
    public static void main(String[] args) {
        int nums[]={1, 2, 3, 4};
        int result[]=productExceptSelf(nums);
        System.out.println(Arrays.toString(result));
    }
    
}

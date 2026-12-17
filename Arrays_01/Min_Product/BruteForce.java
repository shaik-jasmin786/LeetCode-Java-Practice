package Arrays_01.Min_Product;

public class BruteForce {
    public static int minProSub(int[] nums){
        int minProduct=Integer.MAX_VALUE;

        for(int i=0;i<nums.length;i++){
            int product=1;
            for(int j=i;j<nums.length;j++){
                product *=nums[j];
                minProduct=Math.min(product, minProduct);
            }
        }
        return minProduct;
    }
    public static void main(String[] args) {
        int nums[]={2, 3, -2, 4};
        int result=minProSub(nums);
        System.out.println(result);
    }
    
}

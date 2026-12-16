package Arrays_01.Min_Sum;

public class Optimized {
    public static int minSubArry(int []nums){
        int currentSum=nums[0];
        int minSum=nums[0];

        for(int i=1;i<nums.length;i++){
            currentSum=Math.min(nums[i], currentSum+nums[i]);
            minSum=Math.min(minSum, currentSum);
        }

        return minSum;
    }
    public static void main(String[] args) {
        int nums[]={2, -3, 4, -5, 2, -1};
        int result=minSubArry(nums);
        System.out.println(result);
    }
}

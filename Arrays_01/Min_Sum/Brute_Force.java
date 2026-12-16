package Arrays_01.Min_Sum;

public class Brute_Force {
    public static int minSubArry(int[] nums){
        int minSum=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            int sum=0;
            for(int j=i;j<nums.length;j++){
                sum +=nums[j];
                minSum=Math.min(minSum, sum);
            }
        }
        return minSum;
    }
    public static void main(String[] args) {
        int nums[]= {2, -3, 4, -5, 2, -1};
        int result=minSubArry(nums);
        System.out.println(result);
    }
}

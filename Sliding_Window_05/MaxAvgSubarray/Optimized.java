package Sliding_Window_05.MaxAvgSubarray;

public class Optimized {
    public static double findmaxavg(int[] nums,int k){
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        int maxsum=sum;
        for(int i=k;i<nums.length;i++){
            sum=sum-nums[i-k]+nums[i];
            maxsum=Math.max(maxsum, sum);
        }
        return (double) maxsum/k;
    }
    public static void main(String[] args) {
        int []nums={1, 12, -5, -6, 50, 3};;
        int k=4;
        System.out.println(findmaxavg(nums, k));
    }
}

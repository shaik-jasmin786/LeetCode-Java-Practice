package Sliding_Window_05.MaxAvgSubarray;

public class BruteForce {
    public static double findmaxavg(int[] nums,int k){
        double maxAverage=Double.NEGATIVE_INFINITY;

        for(int i=0;i<nums.length-k;i++){
            int sum=0;
            for(int j=i;j<i+k;j++){
                sum+=nums[j];
            }
            double average=(double) sum / k;
            maxAverage=Math.max(maxAverage, average);
        }
        return  maxAverage;
    }
    public static void main(String[] args) {
        int[] nums={1, 12, -5, -6, 50, 3};
        int k=4;
        System.out.println(findmaxavg(nums, k));
    }
}

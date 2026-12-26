package Two_Pointers_04.MinSubarrayLen;

public class Optimized {
    public static int minSubarrayLen(int[] nums,int target){
        int left=0;int sum=0;
        int minLength=Integer.MAX_VALUE;

        for(int right=0;right<nums.length;right++){
            sum +=nums[right];

            while (sum >= target) {
                int length=right-left+1;
                minLength=Math.min(minLength,length);

                sum -=nums[left];
                left++;  
            }
        }
        if(minLength==Integer.MAX_VALUE){
            return 0;
        }
        return minLength;
    }
    public static void main(String[] args) {
        int nums[]={2,3,1,2,4,3};
        int target=7;
        System.out.println(minSubarrayLen(nums, target));
    }
    
}

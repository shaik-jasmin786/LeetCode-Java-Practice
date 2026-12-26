package Two_Pointers_04.MinSubarrayLen;

public class BruteForce {
    public static int minSubarrayLen(int []nums,int target){
        int minLength=Integer.MAX_VALUE;

        for(int i=0;i<nums.length;i++){
            int sum=0;
            for(int j=i;j<nums.length;j++){
                sum +=nums[j];
                
                if(sum >= target){
                    int length=j-i+1;
                    minLength=Math.min(minLength, length);

                }
            }
        }
        if(minLength == Integer.MAX_VALUE){
            return  0;
        }
        return minLength;
    }
    public static void main(String[] args) {
        int []nums={2,3,1,2,4,3};
        int target=7;
        System.out.println(minSubarrayLen(nums, target));
    }
    
}

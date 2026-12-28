package Two_Pointers_04.MaxConsOnes;

public class Optimized {
    public static int longestOnes(int []nums,int k){
        int left=0;
        int zeroCount=0;int maxlength=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0){
                zeroCount++;
            }
            while (zeroCount > k) {
                if(nums[left]==0){
                    zeroCount--;
                }
                left++;      
            }
            int length=right-left+1;
            maxlength=Math.max(maxlength, length);
        }
        return maxlength;
    }
    public static void main(String[] args) {
        int []nums={1,1,1,0,0,0,1,1,1,1,0};
        int target=2;
        System.out.println(longestOnes(nums, target));
    }
    
}

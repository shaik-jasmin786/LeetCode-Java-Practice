package Two_Pointers_04.MaxConsOnes;

public class BruteForce {
    public static int longestOnes(int[] nums,int k){
        int maxlength=0;
        for(int i=0;i<nums.length;i++){
            int zeroCount=0;
            for(int j=i;j<nums.length;j++){
                if(nums[j]==0){
                    zeroCount++;
                }
                while (zeroCount <= k) {
                    int length=j-i+1;
                    maxlength=Math.max(maxlength, length);
                }
            }
        }
        return maxlength;
    }

    public static void main(String[] args) {
        int nums[]={1,1,1,0,0,0,1,1,1,1,0};
        int target=2;
        System.out.println(longestOnes(nums, target));
    }
    
}

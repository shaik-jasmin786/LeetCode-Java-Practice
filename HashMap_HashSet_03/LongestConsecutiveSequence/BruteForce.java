package HashMap_HashSet_03.LongestConsecutiveSequence;

public class BruteForce {
    public static int LongestConsecutive(int[] nums){
        int maxLength=0;
        for(int i=0;i<nums.length;i++){
            int currentNum=nums[i];
            int count=1;

            while (linearSearch(nums,currentNum+1)){
                currentNum++;
                count++;
            } 
            maxLength=Math.max(maxLength, count);
            }
        return maxLength;
    }
    public static boolean linearSearch(int []nums,int target){
        for(int num:nums){
            if(num==target){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int nums[]= {100, 4, 200, 1, 3, 2};
        int result=LongestConsecutive(nums);
        System.out.println(result);
    }
    
}

package HashMap_HashSet_03.SubArray_Sum_Equals_K;

public class BruteForce {
    public static int SubArraySum(int nums[],int target){
        int count=0;
        for(int i=0;i<nums.length;i++){
            int sum=0;
            for(int j=i;j<nums.length;j++){
                sum+=nums[j];
                if(sum == target){
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int nums[]={1,2,3};
        int result=SubArraySum(nums,3);
        System.out.println(result);

    }
    
}

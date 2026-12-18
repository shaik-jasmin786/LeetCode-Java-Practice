package HashMap_HashSet_03.SubArray_Sum_Equals_K;

import java.util.HashMap;

public class Optimized {
    public static int SubArraySum(int nums[],int k){
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0, 1);
        int prefixSum=0;
        int count=0;

        for(int num:nums){
            prefixSum +=num;
            int required=prefixSum-k;
            count +=map.getOrDefault(required,0);
            map.put(prefixSum,map.getOrDefault(prefixSum, 0)+1);
        }
        return count;
    }
    public static void main(String[] args) {
        int nums[]={1,2,3};
        int result=SubArraySum(nums,3);
        System.out.println(result);
    }
}

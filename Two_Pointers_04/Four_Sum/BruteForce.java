package Two_Pointers_04.Four_Sum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BruteForce {
    public static List<List<Integer>> fourSum(int []nums,int target){
        Set<List<Integer>> result=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                for(int k=j+1;k<nums.length;k++){
                    for(int l=k+1;l<nums.length;l++){
                        long sum=(long) nums[i]+nums[j]+nums[k]+nums[l];
                        if(sum==target){
                            List<Integer> qudruplet=Arrays.asList(nums[i],nums[j],nums[k],nums[l]);
                            Collections.sort(qudruplet);
                            result.add(qudruplet);
                        }
                    }
                }
            }
        }
        return new ArrayList<>(result);
    }
    public static void main(String[] args) {
        int nums[]= {1, 0, -1, 0, -2, 2};
        int target=0;
        System.out.println(fourSum(nums, target));
    }
    
}

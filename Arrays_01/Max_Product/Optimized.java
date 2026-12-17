package Arrays_01.Max_Product;

public class Optimized {
    public static int maxProSub(int []nums){
        int maxProduct=nums[0];
        int minProduct=nums[0];
        int result=nums[0];

        for(int i=1;i<nums.length;i++){
            int num=nums[i];
            if(num < 0){
                int temp=maxProduct;
                maxProduct=minProduct;
                minProduct=temp;
            }
            maxProduct=Math.max(num, maxProduct*num);
            minProduct=Math.max(num, minProduct*num);
            result=Math.max(result, maxProduct);
        }
        return result;
    }
    public static void main(String[] args) {
        int nums[]={2, 3, -2, 4};
        int answer=maxProSub(nums);
        System.out.println(answer);
    }
    
}

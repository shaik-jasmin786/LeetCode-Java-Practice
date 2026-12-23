package Two_Pointers_04.TrappingWater;

public class Optimized {
    public static int trap(int[] height){
        int left=0;
        int right=height.length-1;
        int maxLeft=0;
        int maxRight=0;int totalwater=0;
        while (left < right) {
            if(height[left] <= height[right]){
                if(height[left] >=maxLeft){
                    maxLeft=height[left];
                }
                else{
                    totalwater +=maxLeft-height[left];
                }
                left++;
            }
            else{
                if(height[right]>=maxRight){
                    maxRight=height[right];
                }
                else{
                    totalwater+=maxRight-height[right];
                }
                right--;
            }
            
        }
        return totalwater;
    }
    public static void main(String[] args) {
        int[] height={0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(height));
    }
    
}

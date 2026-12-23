package Two_Pointers_04.TrappingWater;

public class BruteForce {
    public static int trap(int[] height){
        int totalwater=0;
        for(int i=0;i<height.length;i++){
            int maxLeft=0;
            for(int j=0;j<i;j++){
                maxLeft=Math.max(maxLeft, height[j]);
            }
            int maxRight=0;
            for(int j=i+1;j<height.length;j++){
                maxRight=Math.max(maxRight, height[j]);
            }
            int water=Math.min(maxLeft, maxRight)-height[i];
            
            if(water > 0){
                totalwater +=water;
            }
        }
        return totalwater;
    }
    public static void main(String[] args) {
        int []height={0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(height));
    }
    
}

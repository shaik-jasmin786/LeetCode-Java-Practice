package Two_Pointers_04.Container_Most_Water;

public class Optimized {
    public static int maxArea(int[] height){
        int left=0;
        int right=height.length-1;
        int maxarea=0;
        while (left < right) {
            int width=right-left;
            int currentArea=Math.min(height[left], height[right])*width;
            maxarea=Math.max(maxarea, currentArea);

            if(height[left] < height[right]){
                left++;
            }
            else{
                right--;
            }
            
        }
        return maxarea;
    }
    public static void main(String[] args) {
        int []height={1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
    }
}

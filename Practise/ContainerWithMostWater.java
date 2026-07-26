public class ContainerWithMostWater {
    class Solution {
    public int maxArea(int[] height) {
        int maxValue = Integer.MIN_VALUE;

        int left = 0;
        int right = height.length - 1;

        while(left <= right){
            int width = right - left;
            int length = Math.min(height[left], height[right]);
            int area = width * length;

            maxValue = Math.max(area, maxValue);

            if(height[left] <= height[right]){
                left++;
            }else{
                right--;
            }
        }

        return maxValue;
    }
}
}

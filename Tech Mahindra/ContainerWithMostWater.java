import java.util.*;

class Solution1{
    public int maxArea(int[] height){
        int maxWater = 0;

        for(int i = 0; i < height.length; i++){
            for(int j = i + 1; j < height.length; j++){
                int width = j - i;

                int minHeight = Math.min(height[i], height[j]);

                int area = width * minHeight;

                maxWater = Math.max(maxWater, area);
            }
        }

        return maxWater;
    }
}

class Solution2{
    public int maxArea(int[] height){
        int left = 0;
        int right = height.length - 1;

        int maxWater = 0;

        while(left < right){
            int width = right - left;

            int minHeight = Math.min(height[left], height[right]);

            int area = width * minHeight;

            maxWater = Math.max(maxWater, area);

            if(height[left] < height[right]){
                left++;
            } else{
                right--;
            }
        }

        return maxWater;
    }
}
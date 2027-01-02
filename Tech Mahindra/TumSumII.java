import java.util.*;

class Solution1{
    public int[] twoSum(int[] numbers, int target){
        int n = numbers.length;

        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                if(numbers[i] + numbers[j] == target){
                    return new int[]{i + 1, j + 1};
                }
            }
        }
        return new int[]{-1,-1};
    }
}

class Solution2{
    public int[] twoSum(int[] nums, int target){
        int left = 0;
        int right = nums.length - 1;

        while(left < right){
            int sum = nums[left] + nums[right];

            if(sum == target){
                return new int[]{left + 1, right + 1};
            }
            else if(sum < target){
                left++;
            }
            else{
                right--;
            }
        }
        return new int[]{-1,-1};
    }
}
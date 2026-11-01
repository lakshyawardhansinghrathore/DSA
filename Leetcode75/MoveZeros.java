import java.util.*;
class Solution {
    public void moveZeroes(int[] nums) {
        int val = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != 0){
                nums[val] = nums[i];
                val++;
            }
        }
        for(int i = val; i < nums.length; i++){
            nums[i] = 0;
        }
    }
}

class Solution2{
    public void moveZeroes(int[] nums) {
        int j = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
    }
}
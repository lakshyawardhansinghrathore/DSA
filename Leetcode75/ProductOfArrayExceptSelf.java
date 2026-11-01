import java.util.*;

class Solution{
    public int[] productExceptSelf(int[] nums){
        int zeroCount = 0;
        int product = 1;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0) zeroCount++;
            else{
                product *= nums[i];
            }
        }

        int[] ans = new int[nums.length];

        if(zeroCount >= 2){
            return ans;
        }

        if(zeroCount == 1){
            for(int i = 0; i < nums.length; i++){
                if(nums[i]== 0){
                    ans[i] = product;
                }
            }
            return ans;
        }

        for(int i = 0; i < nums.length; i++){
            ans[i] = product / nums[i];
        }
        return ans;
    }
}
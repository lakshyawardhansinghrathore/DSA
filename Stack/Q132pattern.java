import java.util.*;

public class Q132pattern{
    public boolean find132pattern(int[] nums){
        Deque<Integer> stack = new ArrayDeque<>();
        int third = Integer.MIN_VALUE;

        for(int i = nums.length; i >= 0; i--){
            if(nums[i] < third){
                return true;
            }

            while(!stack.isEmpty() && stack.peek() < nums[i]){
                third = stack.pop();
            }
            stack.push(nums[i]);
        }
        return false;
    }
}
import java.util.*;
// M1
class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ans = new ArrayList<>();
        int idx = 0;

        for(int i = 1; i <= n && idx < target.length; i++){
            ans.add("Push");
            if(target[idx] == i){
                idx++;
            }else{
                ans.add("Pop");
            }
        }

        return ans;
    }
}

// M2
class Solution2 {
    public List<String> buildArray(int[] target, int n) {
        List<String> ans = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        int idx = 0;

        for (int i = 1; i <= n && idx < target.length; i++) {
            stack.push(i);
            ans.add("Push");

            if (stack.peek() != target[idx]) {
                stack.pop();
                ans.add("Pop");
            } else {
                idx++;
            }
        }
        return ans;
    }
}
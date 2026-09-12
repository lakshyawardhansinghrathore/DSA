import java.util.*;
class ClumsyFactorial {
    public int clumsy(int n) {
        Stack<Integer> stack = new Stack<>();

        stack.push(n);
        int idx = 1;
        for(int i = n-1; i>0; i--){
            if(idx == 1){
                stack.push(stack.pop() * i);
            }
            else if(idx == 2){
                stack.push(stack.pop() / i);
            }
            else if(idx == 3){
                stack.push(i);
            }
            else{
                stack.push(-i);
                idx = 0;
            }
            idx++;
        }
        int ans = 0;
        while(!stack.isEmpty()){
            ans += stack.pop();
        }
        return ans;
    }

}
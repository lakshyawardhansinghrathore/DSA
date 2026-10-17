import java.util.*;

class Solution{
    public String removeKdigits(String num, int k){
        Deque<Character> stack = new ArrayDeque<>();

        for(int i= 0; i < num.length(); i++){
            char ch = num.charAt(i);

            while(!stack.isEmpty() && k > 0 && stack.peek() > ch){
                stack.pop();
                k--;
            }
            stack.push(ch);
        }

        while(k > 0 && !stack.isEmpty()){
            stack.pop();
            k--;
        }

        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        sb.reverse();

        int start = 0;
        while(start < sb.length() && sb.charAt(start) == '0'){
            start++;
        }

        String result = sb.substring(start);
        return result.isEmpty() ? "0" : result;
    }
}
import java.util.*;

class Solution{
    public String reverseParentheses(String s){
        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if(ch == ')'){
                StringBuilder temp = new StringBuilder();

                while (stack.peek() != '(') {
                    temp.append(stack.pop());
                }
                stack.pop();

                for(int j = 0; j < temp.length(); j++){
                    stack.push(temp.charAt(j));
                }
            }else{
                stack.push(ch);
            }
        }

        StringBuilder result = new StringBuilder();

        while(!stack.isEmpty()){
            result.append(stack.removeLast());
        }

        return result.toString();
    }
}


// Optimal way

import java.util.*;

class Solution2 {
    public String reverseParentheses(String s) {
        int n = s.length();
        int[] pair = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        // Step 1: Find matching parentheses
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else if (s.charAt(i) == ')') {
                int j = stack.pop();
                pair[i] = j;
                pair[j] = i;
            }
        }

        // Step 2: Traverse, reversing direction at parentheses
        StringBuilder result = new StringBuilder();
        int direction = 1;

        for (int i = 0; i < n; i += direction) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == ')') {
                i = pair[i];
                direction = -direction;
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}

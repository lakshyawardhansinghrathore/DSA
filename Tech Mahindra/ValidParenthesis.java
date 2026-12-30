import java.util.*;

class Solution1{
    public static boolean isValid(String str){
        Stack<Character> stack = new Stack<>();

        for(char ch : str.toCharArray()){

            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            }
            else{
                if(stack.isEmpty()){
                    return false;
                }

                char top = stack.pop();

                if((ch == ')' && top != '(') ||
                   (ch == '}' && top != '{') ||
                   (ch == ']' && top != '[')){
                    return false;
                   }
            }
        }
        return stack.isEmpty();
    }
    public static void main(String[] args) {

        String str = "{[]}";

        System.out.println(isValid(str));
    }
}


class Solution2 {
    public static boolean isValid(String str) {

        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : str.toCharArray()) {

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            else {

                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if (ch == ')' && top != '(') return false;
                if (ch == '}' && top != '{') return false;
                if (ch == ']' && top != '[') return false;
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        System.out.println(isValid("()[]{}"));
        System.out.println(isValid("([)]"));
        System.out.println(isValid("{[]}"));
    }
}


class Solution3{
    public static boolean isValid(String str) {

        Map<Character, Character> map = new HashMap<>();

        map.put(')', '(');
        map.put('}', '{');
        map.put(']', '[');

        Stack<Character> stack = new Stack<>();

        for (char ch : str.toCharArray()) {

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            else {

                if (stack.isEmpty()) {
                    return false;
                }

                if (stack.pop() != map.getOrDefault(ch, '\0')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        System.out.println(isValid("{[]}"));
    }
}

class Solution4{
    public static boolean isValid(String str) {

        while (str.contains("()") ||
               str.contains("{}") ||
               str.contains("[]")) {

            str = str.replace("()", "");
            str = str.replace("{}", "");
            str = str.replace("[]", "");
        }

        return str.isEmpty();
    }

    public static void main(String[] args) {

        System.out.println(isValid("{[]}"));
        System.out.println(isValid("([)]"));
    }
}

//Normal Parenthesis
class Solution5{
     public static boolean isValid(String str) {

        int count = 0;

        for (char ch : str.toCharArray()) {

            if (ch == '(') {
                count++;
            }
            else if (ch == ')') {
                count--;
            }

            if (count < 0) {
                return false;
            }
        }

        return count == 0;
    }

    public static void main(String[] args) {

        System.out.println(isValid("(())"));
        System.out.println(isValid("())"));
        System.out.println(isValid("(()"));
    }
}

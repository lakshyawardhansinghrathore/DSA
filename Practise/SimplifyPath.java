import java.util.*;
class Solution {
    public String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();

        String[] paths = path.split("/");

        for(String pat : paths){
            if(pat.equals("") || pat.equals(".")){
                continue;
            }
            else if(pat.equals("..")){
                if(!stack.isEmpty()){
                    stack.removeLast();
                }
            }
            else{
                stack.addLast(pat);
            }
        }

        if(stack.isEmpty()){
            return "/";
        }

        StringBuilder sb = new StringBuilder();

        for(String dir: stack){
            sb.append("/").append(dir);
        }

        return sb.toString();


    }
}
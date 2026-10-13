import java.util.*;
public class SimplifyPath {
    public String simplifyPath(String path){
        Deque<String> stk = new ArrayDeque<>();
        String[] paths = path.split("/");

        for(String s : path){
            if(s.equals("") || s.equals(".")){
                continue;
            }
            else if(s.equals("..")){
                if(!stk.isEmpty()){
                    stk.removeLast();
                }
            }else{
                stk.addLast(s);
            }
        }

        if(stk.isEmpty()){
            return "/";
        }

        StringBuilder sb = new StringBuilder();

        for(String s : stk){
            sb.append("/").append(s);
        }

        return sb.toString();

    }
}

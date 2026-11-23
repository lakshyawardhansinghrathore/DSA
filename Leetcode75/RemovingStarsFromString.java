import java.util.*;

class Solution {
    public String removeStars(String s) {
        int stars = 0;
        StringBuilder sb = new StringBuilder();
        for(int i = s.length() - 1; i >= 0; i--){
            char ch = s.charAt(i);
            if(ch == '*'){
                stars++;
            }else{
                if(stars <= 0 & ch != '*'){
                    sb.append(ch);
                }else{
                    stars--;
                }
            }
        }
        return sb.reverse().toString();
    }
}

class Solution2 {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (ch == '*') {
                sb.deleteCharAt(sb.length() - 1);
            } else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}
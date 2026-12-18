// Java

import java.util.*;

public class ReverseString{
    public static String reverseString(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = s.length() -1; i >= 0; i--){
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}

/*
python
class Solution:
    def reverseString(self, s: str) -> str:
        # code here
        return s[::-1]
*/
import java.util.*;

class Solution1{
    public static boolean isRotation(String s1, String s2){

        if(s1.length() != s2.length()){
            return false;
        }

        int n = s1.length();

        for(int i = 0; i < n; i++){
            String rotated = s1.substring(i) + s1.substring(0, i);

            if(rotated.equals(s2)){
                return true;
            }
        }
        return false;
    }
}

class Solution2{
    public static boolean isRotation(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }

        String doubled = s1 + s1;

        int n = s2.length();

        for (int i = 0; i <= doubled.length() - n; i++) {

            int j = 0;

            while (j < n &&
                   doubled.charAt(i + j) == s2.charAt(j)) {
                j++;
            }

            if (j == n) {
                return true;
            }
        }

        return false;
    }
}


class Solution3 {
    public static boolean isRotation(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }

        String doubled = s1 + s1;

        return doubled.contains(s2);
    }

    public static void main(String[] args) {

        String s1 = "ABCD";
        String s2 = "CDAB";

        System.out.println(isRotation(s1, s2));
    }
}

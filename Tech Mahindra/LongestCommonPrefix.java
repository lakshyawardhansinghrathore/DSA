import java.util.*;

class Solution1{
    public String longestCommonPrefix(String[] strs){
        if(strs == null || strs.length == 0){
            return "";
        }

        String prefix = strs[0];

        for(int i = 1; i < strs.length; i++){
            while(!strs[i].startsWith(prefix)){
                prefix = prefix.substring(0, prefix.length() - 1);

                if(prefix.isEmpty()){
                    return "";
                }
            }
        }
        return prefix;
    }
}

class Solution2{
     public String longestCommonPrefix(String[] strs) {

        if (strs == null || strs.length == 0) {
            return "";
        }

        for (int i = 0; i < strs[0].length(); i++) {

            char ch = strs[0].charAt(i);

            for (int j = 1; j < strs.length; j++) {

                if (i >= strs[j].length() ||
                    strs[j].charAt(i) != ch) {

                    return strs[0].substring(0, i);
                }
            }
        }

        return strs[0];
    }
}

class Solution3{
     public String longestCommonPrefix(String[] strs) {

        if (strs == null || strs.length == 0) {
            return "";
        }

        return lcp(strs, 0, strs.length - 1);
    }

    private String lcp(String[] strs, int left, int right) {

        if (left == right) {
            return strs[left];
        }

        int mid = left + (right - left) / 2;

        String lcpLeft = lcp(strs, left, mid);
        String lcpRight = lcp(strs, mid + 1, right);

        return commonPrefix(lcpLeft, lcpRight);
    }

    private String commonPrefix(String a, String b) {

        int minLength = Math.min(a.length(), b.length());

        for (int i = 0; i < minLength; i++) {

            if (a.charAt(i) != b.charAt(i)) {
                return a.substring(0, i);
            }
        }

        return a.substring(0, minLength);
    }
}

class Solution4{
    public String longestCommonPrefix(String[] strs) {

        if (strs == null || strs.length == 0) {
            return "";
        }

        Arrays.sort(strs);

        String first = strs[0];
        String last = strs[strs.length - 1];

        int i = 0;

        while (i < first.length() &&
               i < last.length() &&
               first.charAt(i) == last.charAt(i)) {

            i++;
        }

        return first.substring(0, i);
    }
}
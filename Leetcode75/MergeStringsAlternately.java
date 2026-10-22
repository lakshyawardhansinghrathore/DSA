import java.util.*;

// Approch 1
class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int left = 0;
        int right = 0;
        while(left < word1.length() && right < word2.length()){
            sb.append(word1.charAt(left));
            sb.append(word2.charAt(right));
            left++;
            right++;
        }
        while(left < word1.length()){
            sb.append(word1.charAt(left));
            left++;
        }
        while(right < word2.length()){
            sb.append(word2.charAt(right));
            right++;
        }

        return sb.toString();
    }
}

// Cleaner version
class Solution2 {
    public String mergeAlternately(String word1, String word2) {
        int n = word1.length(), m = word2.length();
        int min = Math.min(n, m);
        StringBuilder sb = new StringBuilder(n + m);
        for (int i = 0; i < min; i++) {
            sb.append(word1.charAt(i)).append(word2.charAt(i));
        }
        sb.append(word1, min, n).append(word2, min, m);
        return sb.toString();
    }
}

// Optimal version
class Solution3 {
    public String mergeAlternately(String word1, String word2) {
        int n = word1.length(), m = word2.length();
        StringBuilder sb = new StringBuilder(n + m); // preallocate capacity
        for (int i = 0; i < Math.max(n, m); i++) {
            if (i < n) sb.append(word1.charAt(i));
            if (i < m) sb.append(word2.charAt(i));
        }
        return sb.toString();
    }
}

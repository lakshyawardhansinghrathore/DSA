import java.util.*;

// Method 1 Brute force -> Using three loops
class Solution {


   // Helper method to check if the window contains all characters from t
   public boolean hasAllRequiredChars(String segment, String t) {
       int[] freq = new int[256];


       // Count characters in t
       for (char ch : t.toCharArray()) {
           freq[ch]++;
       }


       // Decrease frequency based on characters in the segment
       for (char ch : segment.toCharArray()) {
           if (freq[ch] > 0) {
               freq[ch]--;
           }
       }


       // Check if any required character is still left
       for (int count : freq) {
           if (count > 0) {
               return false;
           }
       }


       return true;
   }


   public String minWindow(String s, String t) {
       int sSize = s.length();
       int tSize = t.length();
       String result = "";
       int minLength = Integer.MAX_VALUE;


       // Iterate over all substrings
       for (int left = 0; left < sSize; left++) {
           for (int right = left; right < sSize; right++) {
               String sub = s.substring(left, right + 1);


               if (hasAllRequiredChars(sub, t)) {
                   int subLen = sub.length();
                   if (subLen < minLength) {
                       minLength = subLen;
                       result = sub;
                   }
               }
           }
       }
       return result;
   }
}


// Method 2-> SLiding Window -> O(nlog(n))
class Solution2 {


   // Helper function to check if a substring of given length contains all characters of pattern
   private boolean containsPatternInWindow(String text, String pattern, int windowLen, int[] startRef) {
       int[] freq = new int[256];
       int uniqueChars = 0;


       for (char ch : pattern.toCharArray()) {
           if (freq[ch] == 0) uniqueChars++;
           freq[ch]++;
       }


       int matched = 0;


       for (int i = 0; i < text.length(); i++) {
           freq[text.charAt(i)]--;
           if (freq[text.charAt(i)] == 0) matched++;


           if (i >= windowLen) {
               char leftChar = text.charAt(i - windowLen);
               freq[leftChar]++;
               if (freq[leftChar] == 1) matched--;
           }


           if (i >= windowLen - 1 && matched == uniqueChars) {
               startRef[0] = i - windowLen + 1;
               return true;
           }
       }


       return false;
   }


   public String minWindow(String s, String t) {
       int sLen = s.length();
       int tLen = t.length();


       if (sLen < tLen) return "";


       int left = tLen, right = sLen;
       int minWindowLength = Integer.MAX_VALUE;
       int windowStartIndex = -1;


       while (left <= right) {
           int mid = (left + right) / 2;
           int[] currentStart = new int[1];


           if (containsPatternInWindow(s, t, mid, currentStart)) {
               if (mid < minWindowLength) {
                   minWindowLength = mid;
                   windowStartIndex = currentStart[0];
               }
               right = mid - 1;
           } else {
               left = mid + 1;
           }
       }


       return windowStartIndex == -1 ? "" : s.substring(windowStartIndex, windowStartIndex + minWindowLength);
   }
}


class Solution3 {
   public String minWindow(String s, String t) {
       int[] target = new int[256];


       for (char ch : t.toCharArray()) {
           target[ch]++;
       }


       int n = s.length();
       int i = 0, j = 0;
       int count = 0;
       int required = t.length();
       int start = 0;
       int minLen = Integer.MAX_VALUE;


       while (j < n) {
           if (target[s.charAt(j)] > 0) {
               count++;
           }
           target[s.charAt(j)]--;


           while (count == required) {
               if (minLen > j - i + 1) {
                   minLen = j - i + 1;
                   start = i;
               }


               target[s.charAt(i)]++;
               if (target[s.charAt(i)] > 0) {
                   count--;
               }


               i++;
           }
           j++;
       }
       return (minLen == Integer.MAX_VALUE) ? "" : s.substring(start, start + minLen);
   }
}

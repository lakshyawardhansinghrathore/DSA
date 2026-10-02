// Permutation In String
import java.util.*;

// Using Sorting and Comparision
class Solution {
   public boolean checkInclusion(String s1, String s2) {
       int n = s1.length();
       int m = s2.length();
       if (n > m) return false;


       char[] s1Arr = s1.toCharArray();
       Arrays.sort(s1Arr);


       for (int i = 0; i <= m - n; i++)
       {
           char[] temp = s2.substring(i, i + n).toCharArray();
           Arrays.sort(temp);
           if (Arrays.equals(temp, s1Arr))
           return true;
       }
       return false;
   }
}

// Anagram Check using Character Frequency
class Solution2 {
   private boolean isAnagram(String a, String b) {
       int[] count = new int[26];


       for (char c : a.toCharArray())
           count[c - 'a']++;


       for (char c : b.toCharArray())
           count[c - 'a']--;


       for (int i = 0; i < 26; i++)
           if (count[i] != 0)
               return false;
       return true;
   }


   public boolean checkInclusion(String s1, String s2) {
       int n = s2.length(), m = s1.length();
       if (m > n) return false; // Edge case


       for (int i = 0; i <= n - m; i++) {
           String sub = s2.substring(i, i + m);
           if (isAnagram(sub, s1)) {
               return true;
           }
       }
       return false;
   }
}

//Using Sliding Window with Character Frequency Matching
class Solution {
   public boolean checkInclusion(String s1, String s2) {
       int n1 = s1.length();
       int n2 = s2.length();
       if (n1 > n2) return false;


       int[] count1 = new int[26];
       int[] count2 = new int[26];


       for (int i = 0; i < n1; i++) {
           count1[s1.charAt(i) - 'a']++;
           count2[s2.charAt(i) - 'a']++;
       }


       if (Arrays.equals(count1, count2)) return true;


       int j = 0;
       for (int i = n1; i < n2; i++)
       {
           count2[s2.charAt(i) - 'a']++;
           count2[s2.charAt(j) - 'a']--;
           if (Arrays.equals(count1, count2))
           return true;


           j++;
       }
       return false;
   }
}




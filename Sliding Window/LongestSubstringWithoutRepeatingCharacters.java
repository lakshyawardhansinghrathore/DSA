import java.util.*;

public class LongestSubstringWithoutRepeatingCharacters{
    public static void main(String[] args) {
        Solution obj = new Solution();
        String input = "cadbzabcd";

        int length = obj.LongestSubstringWithoutRepeatingCharacters(input);
        System.out.println(length);
    }
}

class Solution{

    //Brute Force
    public int LongestSubstringWithoutRepeatingCharacters(String input){
        int n = input.length();
        int maxLength = 0;
        

        for(int i = 0; i < n; i++){
            int[] hash = new int[255];
            for(int j = i; j < n; j++){
                if(hash[input.charAt(j)] == 1) break;
                hash[input.charAt(j)] = 1;

                int Length = j - i + 1;
                maxLength = Math.max(Length, maxLength);
            }
        }
        return maxLength;
    }

    //Optimal
    public int LongestString(String s){
        HashMap<Character, Integer> lastSeen = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for(int right = 0; right < s.length(); right++){
            char ch = s.charAt(right);

            if(lastSeen.containsKey(ch) && lastSeen.get(ch) >= left){
                left = lastSeen.get(ch) + 1;
            }

            lastSeen.put(ch, right);

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
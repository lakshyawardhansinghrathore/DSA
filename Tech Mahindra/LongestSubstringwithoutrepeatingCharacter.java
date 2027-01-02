import java.util.*;

class Solution1{
    public int lengthOfLongestSubstring(String s){
        int maxLength = 0;
        int n = s.length();

        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                HashSet<Character> set = new HashSet<>();

                boolean isUnique = true;

                for(int k = i; k <= j; k++){
                    if(set.contains(s.charAt(k))){
                        isUnique = false;
                        break;
                    }
                    set.add(s.charAt(k));
                }

                if(isUnique){
                    maxLength = Math.max(maxLength, j - i + 1);
                }
            }
        }
        return maxLength;
    }
}

class Solution2{
    public int lengthOfLongestSubstring(String s){
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;

        for(int right = 0; right < s.length(); right++){
            char ch = s.charAt(right);

            while(set.contains(ch)){
                set.remove(s.charAt(left));
                left++;
            }

            set.add(ch);

            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}

class Solution3{
    public int lengthOfLongestSubstring(String s){
        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for(int right = 0; right < s.length(); right++){
            char ch = s.charAt(right);

            if(map.containsKey(ch)){
                left = Math.max(left, map.get(ch) + 1);
            }
            map.put(ch, right);

            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}
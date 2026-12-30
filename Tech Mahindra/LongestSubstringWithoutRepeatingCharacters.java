import java.util.*;

class Solution1 {
    public int lengthOfLongestSubstring(String s) {

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            for (int j = i; j < s.length(); j++) {

                String sub = s.substring(i, j + 1);

                HashSet<Character> set = new HashSet<>();

                boolean unique = true;

                for (char ch : sub.toCharArray()) {

                    if (set.contains(ch)) {
                        unique = false;
                        break;
                    }

                    set.add(ch);
                }

                if (unique) {
                    maxLength = Math.max(maxLength, sub.length());
                }
            }
        }

        return maxLength;
    }
}


class Solution2{
    public int lengthOfLongestSubstring(String s) {

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            HashSet<Character> set = new HashSet<>();

            for (int j = i; j < s.length(); j++) {

                char ch = s.charAt(j);

                if (set.contains(ch)) {
                    break;
                }

                set.add(ch);

                maxLength = Math.max(
                    maxLength,
                    j - i + 1
                );
            }
        }

        return maxLength;
    }
}

class Solution3{
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            while (set.contains(ch)) {

                set.remove(s.charAt(left));

                left++;
            }

            set.add(ch);

            maxLength = Math.max(
                maxLength,
                right - left + 1
            );
        }

        return maxLength;
    }
}

class Solution4{
    public int lengthOfLongestSubstring(String s){
        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for(int right = 0; right < s.length(); right++){
            char ch = s.charAt(right);

            if (map.containsKey(ch)) {

                left = Math.max(
                    left,
                    map.get(ch) + 1
                );
            }

            map.put(ch, right);

            maxLength = Math.max(
                maxLength,
                right - left + 1
            );
        }

        return maxLength;
    }
}

class Solution5{
     public int lengthOfLongestSubstring(String s) {

        int[] lastSeen = new int[128];

        Arrays.fill(lastSeen, -1);

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            if (lastSeen[ch] >= left) {

                left = lastSeen[ch] + 1;
            }

            lastSeen[ch] = right;

            maxLength = Math.max(
                maxLength,
                right - left + 1
            );
        }

        return maxLength;
    }
}
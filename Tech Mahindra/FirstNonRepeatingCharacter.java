import java.util.*;

class Solution1{
    public char firstNonRepeating(String s){
        for(int i = 0; i < s.length(); i++){
            boolean unique = true;

            for(int j = 0; j < s.length(); j++){
                if(i != j && s.charAt(i) == s.charAt(j)){
                    unique = false;
                    break;
                }
            }

            if(unique){
                return s.charAt(i);
            }
        }

        return '#';
    }
}

class Solution2{
    public char firstNonRepeating(String s){
        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(char ch : s.toCharArray()){
            if(map.get(ch) == 1){
                return ch;
            }
        }
        return '#';
    }
}

class Solution3{
    public char firstNonRepeating(String s){
        int[] freq = new int[26];

        for(int i = 0; i < s.length(); i++){
            freq[s.charAt(i) - 'a']++;
        }

        for(int i = 0; i < s.length(); i++){
            if(freq[s.charAt(i) - 'a'] == 1){
                return s.charAt(i);
            }
        }
        return '#';
    }
}

class Solution4{
    public char firstNonRepeating(String s){
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            if(entry.getValue() == 1){
                return entry.getKey();
            }
        }

        return '#';
    }
}
import java.util.*;

//Using an Integer Array to stroe the values
class Answer{
    public static int Substring(String s){
        int totalBeauty = 0;
        for(int i = 0; i < s.length(); i++){
            int[] freq = new int[26];
            for(int j = i; j < s.length(); j++){
                char ch = s.charAt(j);
                freq[ch - 'a']++;

                int maxCount = 0;
                int minCount = Integer.MAX_VALUE;

                for(int f : freq){
                    if(f > 0){
                        maxCount = Math.max(maxCount, f);
                        minCount = Math.min(minCount, f);
                    }
                }
                totalBeauty += (maxCount - minCount);
            }
        }
        return totalBeauty;
    }
}

//Using HashMap
class Answer2 {
    public static int Substring(String s){
        int totalBeauty = 0;
        for (int i = 0; i < s.length(); i++) {
            HashMap<Character, Integer> map = new HashMap<>();

            for (int j = i; j < s.length(); j++) {
                char ch = s.charAt(j);
                map.put(ch, map.getOrDefault(ch, 0) + 1);

                int maxCount = Integer.MIN_VALUE;
                int leastCount = Integer.MAX_VALUE;

                for (Map.Entry<Character, Integer> entry : map.entrySet()) {
                    int count = entry.getValue();

                    if (count > maxCount) {
                        maxCount = count;
                    }

                    if (count < leastCount) {
                        leastCount = count;
                    }
                }

                totalBeauty += (maxCount - leastCount);
            }
        }
        return totalBeauty;
    }
}
import java.util.*;
class Solution {
    public int minimumPushes(String word) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : word.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        ArrayList<Integer> frequencies = new ArrayList<>(map.values());

        Collections.sort(frequencies, Collections.reverseOrder());

        int answer = 0;

        for (int i = 0; i < frequencies.size(); i++) {
            int pushes = (i / 8) + 1;
            answer += frequencies.get(i) * pushes;
        }

        return answer;
    }
}
import java.util.*;

public class SortCharactersByFrequency {
    public String frequencySort(String s){
        StringBuilder answer = new StringBuilder();
        HashMap<Character, Integer> hm = new HashMap<>();

        for(char ch : s.toCharArray()){
            hm.put(ch , hm.getOrDefault(ch, 0) + 1);
        }

        List<Character> list = new ArrayList<>();

        list.sort((obj1, obj2) -> hm.get(obj2) - hm.get(obj1));

        for(char ch : list){
            for(int i= 0; i < hm.get(ch); i++){
                answer.append(ch);
            }
        }

        return answer.toString();
    }    
}

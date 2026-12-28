import java.util.*;

class Solution1{
    public static void main(String[] args){
        String str = "programming";

        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : str.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        System.out.println(map);
    }
}

class Solution2{
    public static void main(String[] args){
        String str = "programming";

        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : str.toCharArray()){
            if(map.containsKey(ch)){
                map.put(ch, map.gt(ch) + 1);
            }else{
                map.put(ch, 1);
            }
        }

        System.out.println(map);
    }
}

class Solution3{
    public static void main(String[] args){
        String str = "programming";

        int[] freq = new int[128];

        for(int i = 0; i < str.length(); i++){
            freq[str.charAt(i)]++;
        }

        for(int i = 0; i < 128; i++){
            if(freq[i] > 0){
                System.out.println((char) i + "->" + freq[i]);
            }
        }
    }
}

class Solution4{
    public static void main(String[] args){
        String str = "programming";

        int[] freq = new int[65536];

        for(char ch: str.toCharArray()){
            freq[ch]++;
        }

        for(int i = 0; i < freq.length; i++){
            if(freq[i] > 0){
                System.out.println((char)i + "->" + freq[i]);
            }
        }
    }
}

class Solution5{
    public static void main(String[] args) {

        String str = "programming";

        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        map.forEach((key, value) ->
            System.out.println(key + " -> " + value)
        );
    }
}

class Solution5{
    public static void main(String[] args) {

        String str = "programming";

        TreeMap<Character, Integer> map = new TreeMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        map.forEach((key, value) ->
            System.out.println(key + " -> " + value)
        );
    }
}
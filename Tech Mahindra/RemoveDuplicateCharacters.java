import java.util.*;

class Solution1{
    public static void main(String[] args) {
        String str = "programming";

        LinkedHashSet<Character> set = new LinkedHashSet<>();

        for(char ch : str.toCharArray()){
            set.add(ch);
        }

        StringBuilder result = new StringBuilder();

        for(char ch : set){
            result.append(ch);
        }

        System.out.println(result);
    }
}

class Solution2{
    public static void main(String[] args){
        String str = "programming";

        Set<Character> set = new HashSet<>();
        StringBuilder result = new StringBuilder();

        for(char ch : str.toCharArray()){

            if(set.add(ch)){
                result.append(ch);
            }
        }

        System.out.println(result);
    }
}

class Solution3 {
    public static void main(String[] args){
        String str = "programming";

        StringBuilder result = new StringBuilder();

        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);

            if(result.indexOf(String.valueOf(ch)) == -1){
                result.append(ch);
            }
        }

        System.out.println(result);
    }
}

class Solution4{
    public static void main(String[] args) {

        String str = "programming";

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {

            boolean duplicate = false;

            for (int j = 0; j < i; j++) {

                if (str.charAt(i) == str.charAt(j)) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                result.append(str.charAt(i));
            }
        }

        System.out.println(result);
    }
}

class Solution5{
    public static void main(String[] args) {

        String str = "programming";

        boolean[] visited = new boolean[128];

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (!visited[ch]) {
                result.append(ch);
                visited[ch] = true;
            }
        }

        System.out.println(result);
    }
}

class Solution6{
    public static void main(String[] args) {

        String str = "programming";

        boolean[] visited = new boolean[65536];

        StringBuilder result = new StringBuilder();

        for (char ch : str.toCharArray()) {

            if (!visited[ch]) {
                result.append(ch);
                visited[ch] = true;
            }
        }

        System.out.println(result);
    }
}
import java.util.*;

class Solution{
    public int compress(char[] chars){
        int count = 1;
        int val = 0;
        for(int i = 0; i < chars.length; i++){
            if(chars[i] == chars[i - 1]){
                count++;
            }else{
                chars[val++] = chars[i - 1];
                if(count > 1){
                    for(char c : String.valueOf(count).toCharArray()){
                        chars[val++] = c;
                    }
                }
                count = 1;
            }
        }
        chars[val++] = chars[chars.length - 1];
        if(count > 1){
            for(char c : String.valueOf(count).toCharArray()){
                chars[val++] = c;
            }
        }
        return val;
    }
}

//Optimal Way ->
class Solution2{
    public int compress(char[] chars){
        int write = 0;
        int i = 0;

        while(i < chars.length){
            char current = chars[i];
            int count = 0;

            while( i < chars.length && chars[i] == current){
                count++;
                i++;
            }
            chars[write++] = current;

            if (count > 1) {
                for (char c : String.valueOf(count).toCharArray()) {
                    chars[write++] = c;
                }
            }
        }

        return write;
    }
}
import java.util.*;

class Solution1{
    public int compress(char[] chars){
        StringBuilder sb = new StringBuilder();

        int i = 0;

        while(i < chars.length){
            char current = chars[i];
            int count = 0;

            while(i < chars.length && chars[i] == current){
                count++;
                i++;
            }

            sb.append(current);

            if(count > 1){
                sb.append(count);
            }
        }
        for(int j = 0; j < sb.length(); j++){
            chars[j] = sb.charAt(j);
        }
        return sb.length();
    }
}


class Solution2{
    public int compress(char[] chars){
        int index = 0;
        int i = 0;

        while(i < chars.length){
            char current = chars[i];
            int count = 0;

            while(i < chars.length && chars[i] == current){
                count++;
                i++;
            }

            chars[index++] = current;

            if(count > 1){
                String num = String.valueOf(count);

                for(char ch : num.toCharArray()){
                    chars[index++] = ch;
                }
            }
        }
        return index;
    }
}

class Solution3{
    public int compress(char[] chars){
        int index = 0;
        int i = 0;

        while(i < chars.length){
            char current = chars[i];
            int start = i;

            while(i < chars.length && chars[i] == current){
                i++;
            }

            int count = i - start;

            chars[index++] = current;

            if (count > 1) {

                int digitStart = index;

                // Write digits in reverse order
                while (count > 0) {
                    chars[index++] =
                        (char) ('0' + count % 10);

                    count /= 10;
                }

                // Reverse the digits
                int left = digitStart;
                int right = index - 1;

                while (left < right) {
                    char temp = chars[left];
                    chars[left] = chars[right];
                    chars[right] = temp;

                    left++;
                    right--;
                }
            }
        }

        return index;
    }
}
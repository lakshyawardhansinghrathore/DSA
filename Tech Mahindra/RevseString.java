import java.util.*;

class Solution1{
    public String reverseString(String s){
        StringBuilder sb = new StringBuilder();
        return sb.reverse().toString();
    }
}

class Solution2{
    public String reverseString(String s){
        String result = "";

        for(int i = s.length() - 1; i >= 0; i--){
            result += s.charAt(i);
        }
        return result;
    }
}

class Solution3{
    public String reverseString(String s){
        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while(left < right){
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }
}

class Solution4{
    public String reverseString(String s){
        if(s.length() <= 1){
            return s;
        }
        return reverseString(s.substring(1) + s.charAt(0));
    }
}
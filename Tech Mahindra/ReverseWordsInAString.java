import java.util.*;

class Solution1{
     public String reverseWords(String s) {

        s = s.trim();

        String[] words = s.split("\\s+");

        StringBuilder result = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {

            result.append(words[i]);

            if (i > 0) {
                result.append(" ");
            }
        }

        return result.toString();
    }
}

class Solution2{
    public String reverseWords(String s) {

        s = s.trim();

        String[] words = s.split("\\s+");

        List<String> list = new ArrayList<>(
            Arrays.asList(words)
        );

        Collections.reverse(list);

        return String.join(" ", list);
    }
}

class Solution3{
    public String reverseWords(String s) {

        Deque<String> deque = new ArrayDeque<>();

        int i = 0;
        int n = s.length();

        while (i < n) {

            while (i < n && s.charAt(i) == ' ') {
                i++;
            }

            StringBuilder word = new StringBuilder();

            while (i < n && s.charAt(i) != ' ') {

                word.append(s.charAt(i));
                i++;
            }

            if (word.length() > 0) {
                deque.offerFirst(word.toString());
            }
        }

        return String.join(" ", deque);
    }
}

class Solution4{
    public String reverseWords(String s) {

        StringBuilder result = new StringBuilder();

        int i = s.length() - 1;

        while (i >= 0) {

            // Skip spaces
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }

            if (i < 0) {
                break;
            }

            int end = i;

            // Find beginning of word
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            int start = i + 1;

            // Add space between words
            if (result.length() > 0) {
                result.append(" ");
            }

            // Append current word
            result.append(s.substring(start, end + 1));
        }

        return result.toString();
    }
}


class Solution5{
    public String reverseWords(String s) {

        char[] arr = s.toCharArray();

        // Reverse entire character array
        reverse(arr, 0, arr.length - 1);

        // Reverse individual words
        int start = 0;

        for (int end = 0; end <= arr.length; end++) {

            if (end == arr.length || arr[end] == ' ') {

                reverse(arr, start, end - 1);

                start = end + 1;
            }
        }

        // Remove extra spaces
        return cleanSpaces(arr);
    }

    private void reverse(char[] arr, int left, int right) {

        while (left < right) {

            char temp = arr[left];

            arr[left] = arr[right];

            arr[right] = temp;

            left++;
            right--;
        }
    }

    private String cleanSpaces(char[] arr) {

        StringBuilder result = new StringBuilder();

        int i = 0;

        while (i < arr.length) {

            while (i < arr.length && arr[i] == ' ') {
                i++;
            }

            while (i < arr.length && arr[i] != ' ') {

                result.append(arr[i]);

                i++;
            }

            while (i < arr.length && arr[i] == ' ') {
                i++;
            }

            if (i < arr.length) {
                result.append(' ');
            }
        }

        return result.toString();
    }
}
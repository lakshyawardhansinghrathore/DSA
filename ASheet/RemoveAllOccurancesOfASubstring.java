// Remove All Occurrences of a Substring
class Solution {
    public String removeOccurrences(String s, String part) {
        int idx;

        while ((idx = s.indexOf(part)) != -1) {
            s = s.substring(0, idx) +
                s.substring(idx + part.length());
        }

        return s;
    }
}

class Solution2 {
    public String removeOccurrences(String s, String part) {
        StringBuilder sb = new StringBuilder();

        for (char ch : s.toCharArray()) {
            sb.append(ch);

            if (sb.length() >= part.length() &&
                sb.substring(sb.length() - part.length()).equals(part)) {
                sb.delete(sb.length() - part.length(), sb.length());
            }
        }

        return sb.toString();
    }
}
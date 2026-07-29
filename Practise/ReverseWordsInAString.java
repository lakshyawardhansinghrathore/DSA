class Solution {
    public String reverseWords(String s) {
        StringBuilder ans = new StringBuilder();
        s = s.trim();
        int val = s.length() - 1;

        for(int i= s.length() - 1; i >= 0; i--){
            char ch = s.charAt(i);
            if(ch == ' '){
                ans.append(s.substring(i + 1,val + 1));
                ans.append(' ');
                val = i - 1;
            }
            if(i == 0){
                ans.append(s.substring(0,val + 1));
            }
        }

        for (int i = 1; i < ans.length(); ) {
            if (ans.charAt(i) == ' ' && ans.charAt(i - 1) == ' ') {
                ans.deleteCharAt(i);
            } else {
                i++;
            }
        }
        return ans.toString();
    }
}
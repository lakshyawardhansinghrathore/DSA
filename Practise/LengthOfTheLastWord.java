class Solution {
    public int lengthOfLastWord(String s) {
        
        s = s.trim();
        int count = 0;
        for(int i = s.length() - 1; i >= 0; i--){
            count++;
            char ch = s.charAt(i);
            if(ch == ' '){
                return count - 1;
            } 
        }

        return s.length();
    }
}
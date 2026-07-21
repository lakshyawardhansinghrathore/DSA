class IsSubsequence {
    public boolean isSubsequence(String s, String t) {
       int left1 = 0;
       int left2 = 0;
       int count = 0;

       while(left1 < s.length() && left2 < t.length()){
            if(s.charAt(left1) == t.charAt(left2)){
                count++;
                left1++;
                left2++;
            }else{
                left2++;
            }
       } 

       return count == s.length();
    }
}
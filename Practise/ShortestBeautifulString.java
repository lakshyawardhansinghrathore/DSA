class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        int left = 0;
        int count1 = 0;
        int len = Integer.MAX_VALUE;

        for(int right = 0; right < s.length(); right++){
            if(s.charAt(right) == '1') count1++;
            while(count1 > k || (count1 == k && s.charAt(left) == '0')){
                if(s.charAt(left) == '1') count1--;
                left++;
            }
            if(count1 == k) len = Math.min(right - left + 1, len);
        }

        if (len == Integer.MAX_VALUE) return "";

        left = 0;
        int c = 0;
        String ans = null;
        for(int right = 0; right < s.length(); right++){
            if(s.charAt(right) == '1') c++;
            while(c > k || (c == k && s.charAt(left) == '0')){
                if(s.charAt(left) == '1') c--;
                left++;
            }
            if(c == k && right - left + 1 == len){
                String cand = s.substring(left, right + 1);
                if (ans == null || cand.compareTo(ans) < 0) {
                    ans = cand;
                }
            }
        }
        return ans == null ? "" : ans;
    }
}
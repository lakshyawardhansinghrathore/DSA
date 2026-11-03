class Solution {
    public int maxVowels(String s, int k) {
        int left = 0;
        int right = 0;
        int count = 0;
        int max = Integer.MIN_VALUE;

        while(right < s.length()){
            if(right - left + 1 > k){
                if(isVowel(s.charAt(left))) count--;
                left++;
            }

            if(isVowel(s.charAt(right))) count++;

            if(right - left + 1 == k){
                max = Math.max(count, max);
            }
            right++;
        }
        return max;
    }
    private static boolean isVowel(char ch){
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
            return true;
        }
        return false;
    }
}
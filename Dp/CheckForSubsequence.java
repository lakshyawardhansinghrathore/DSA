// Check For Subsequence

// Using dp -> checking for longest common subsequence of both the strings
class Solution {
    public boolean isSubSeq(String s1, String s2) {
        // code here
        int m = s1.length();
        int n = s2.length();
        
        int[][] dp = new int[m + 1][n + 1];
        
        for(int i =  0; i < m + 1; i++){
            for(int j = 0; j < n + 1; j++){
                if( i == 0 || j == 0){
                    dp[i][j] = 0;
                }
            }
        }
        
        for(int i = 1; i < m + 1; i++){
            for(int j = 1; j < n + 1; j++){
                if(s1.charAt(i - 1) == s2.charAt(j - 1)){
                    dp[i][j] = 1 + dp[i- 1][j -1];
                }else{
                    dp[i][j] = Math.max(dp[i- 1][j] , dp[i][j -1]);
                }
            }
        }
        
        return dp[m][n] == m;
    }
};


// Optimal way -> Using two Pointer approach
class Solution1 {
    public boolean isSubSeq(String s1, String s2) {
        // code here
        int i = 0;
        int j = 0;
        
        while(i < s1.length() && j < s2.length()){
            if(s1.charAt(i) == s2.charAt(j)){
                i++;
                j++;
            }else{
                j++;
            }
        }
        
        return i == s1.length();
    }
};
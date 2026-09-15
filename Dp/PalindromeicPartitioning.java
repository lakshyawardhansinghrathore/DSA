// Palindome Partioning 
class Solution {
    static int dp[][];
    public int palPartition(String s) {
        // code here
        int i = 0;
        int j = s.length() - 1;
        dp = new int[1001][1001];

        for(int[] row : dp){
            Arrays.fill(row, - 1);
        }
        
        return solve(s, 0, s.length() -1);
        
    }
    public int solve(String s, int i, int j){
        if(i >= j) return 0;
        
        
        if(dp[i][j] != -1) return dp[i][j];
        
        if(isPalindrome(s, i, j)) return dp[i][j] = 0;
        
        int mini = Integer.MAX_VALUE;
        
        for(int k = i; k < j; k++) {
            if(isPalindrome(s, i, k)) {
                int tempAns = 1 + solve(s, k + 1, j);
                mini = Math.min(mini, tempAns);
            }
        }
        
        dp[i][j] = mini;
        return dp[i][j];
        
    }
    public boolean isPalindrome(String s, int i, int j){
        while(i <= j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
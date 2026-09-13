// Matrix Chain Multiplication using recursion
class Solution {
    static int matrixMultiplication(int arr[]) {
        // code here
        return solve(arr, 1, arr.length -1);
    }
    static int solve(int[] arr, int i, int j){
        if(i >= j) return 0;
        
        int mini = Integer.MAX_VALUE;
        
        for(int k = i; k <= j- 1; k++){
            int tempAns = (solve(arr,i,k) + solve(arr,k + 1, j) + arr[i-1] * arr[k] * arr[j]);
            mini = Math.min(mini, tempAns);
        }
        return mini;
    }
}

// Using memo dp
class Solution {
    static int[][] dp;
    static int matrixMultiplication(int arr[]) {
        // code here

        dp = new int[101][101];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return solve(arr, 1, arr.length -1);
    }
    
    static int solve(int[] arr, int i, int j){
        if(i >= j) return 0;
        
        if(dp[i][j] != -1) return dp[i][j];
        
        int mini = Integer.MAX_VALUE;
        
        for(int k = i; k <= j- 1; k++){
            int tempAns = (solve(arr,i,k) + solve(arr,k + 1, j) + arr[i-1] * arr[k] * arr[j]);
            mini = Math.min(mini, tempAns);
        }
        
        dp[i][j] = mini;
        return dp[i][j];
    }
}
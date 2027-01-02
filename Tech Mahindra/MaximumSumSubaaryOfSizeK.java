import java.util.*;

class Solution1{
    public int maxSubarray(int[] arr, int k){
        int n = arr.length;
        int maxSum = Integer.MIN_VALUE;

        for(int i = 0; i <= n - k; i++){
            int sum = 0;

            for(int j = i; j < i + k; j++){
                sum += arr[j];
            }

            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }
}

class Solution2{
    public int maxSumSubarray(int[] arr, int k){
        int n = arr.length; 

        if(k <= 0 || k > n){
            throw new IllegalArgumentException("Invalid k");
        }

        int windowSum = 0;

        for(int i = 0; i < k; i++){
            windowSum += arr[i];
        }

        int maxSum = windowSum;

        for(int i = k ; i < n; i++){
            windowSum = windowSum - arr[i - k] + arr[i];

            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }
}
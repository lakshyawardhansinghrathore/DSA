import java.util.*;
public class SumOFSubarrayMinimum {
    public int sumSubarrayMins(int[] arr){
        final int MOD = 1_000_000_007;
        int n = arr.length;
        int[] left = new int[n];
        int[] right = new int[n];

        Deque<Integer> stack = new ArrayDeque<>();

        for(int i= 0; i < n; i++){
            while(!stack.isEmpty() && arr[stack.peek()] >= arr[i]){
                stack.pop();
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();
        for(int i = n - 1; i >= 0; i--){
            while(!stack.isEmpty() && arr[stack.peek()] > arr[i]){
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        long ans = 0;
        for(int i= 0; i < n; i++){
            long count = (long)(i - left[i]) * (right[i] - i);
            ans = (ans + arr[i] * count) % MOD;
        }

        return (int)ans;
    }
}

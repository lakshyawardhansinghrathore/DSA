import java.util.*;

public class CountSubsequencesWIthSumK {
    public static void main(String[] args) {
        int arr[] = {4, 2, 10, 5, 1, 3};
        int k = 5;
        System.out.println(solve(arr, 0, k));
    }

    public static int solve(int arr[], int i, int k){
        if(k == 0) return 1;
        if(i == arr.length || k < 0) return 0;

        int notTake = solve(arr, i + 1, k);
        int take = solve(arr, i + 1, k - arr[i]);

        return take + notTake;
    }
}
// Aggressive Cows
import java.util.*;
public class AggressiveCows{
    public static void main(String[] args){
        int arr[] = {4,1,2,8,9};
        int k = 3;
        System.out.println(aggcow(arr,k));
    }

    public static int aggcow(int[] arr, int k){
        Arrays.sort(arr);
        int low = 1;
        int high = arr[arr.length - 1] - arr[0];
        int ans = 0;

        while(low <= high){
            int mid = low + (high - low)/ 2;

            if(inPlace(arr, k ,mid)){
                ans = mid;
                low = mid + 1;
            }else{
                high = mid -1;
            }
        }
        return ans;
    }

    public static boolean inPlace(int arr[], int k, int mid){
        int count = 1;
        int val = arr[0];

        for(int i = 1; i < arr.length; i++){
            if(arr[i] - val >= mid){
                val = arr[i];
                count++;
            }
        }
        if(count >= k) return true;

        return false;
    }
}
import java.util.*;

public class MinimumNoOfPlatform {
    public static int countPlatform(int n, int[] arr, int[] dep){
        Arrays.sort(arr);
        Arrays.sort(dep);

        int platform = 1;
        int result = 1;
        int i =1 , j = 0;

        while(i < n && j < n){
            if(arr[i] <= dep[j]){
                platform++;
                i++;
            }else{
                platform--;
                j++;
            }

            result = Math.max(result, platform);
        }

        return result;
    } 
    
    public static void main(String[] args) {
        int arr[] = {900,945,955,1100,1500,1800};
        int[] dep = {920, 1200, 1130, 1150, 1900, 2000};
        int n = arr.length;
        System.out.println("Minimum Number of platform required "  + countPlatform(n, arr, dep));
    }
}

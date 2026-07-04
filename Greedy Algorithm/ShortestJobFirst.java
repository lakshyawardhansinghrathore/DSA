import java.util.*;

public class ShortestJobFirst {
    // public static int SJF(int[] arr){
    //     Arrays.sort(arr);
    //     int value = 0;
    //     int execute = 0;
    //     int ans = 0;


    //     for(int i = 0; i < arr.length -1; i++){
    //         execute = arr[i];
    //         value += execute;
    //         ans += value;
    //     }

    //     ans = ans / arr.length;
    //     return ans;
    // } 
    
    
    public static int SJF(int[] arr){
        Arrays.sort(arr);

        int waitingTime = 0;
        int currentTime = 0;

        for(int i= 0; i < arr.length; i++){
            waitingTime += currentTime;
            currentTime += arr[i];
        }

        return waitingTime /arr.length;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = {4,3,7,1,2};
        System.out.println(SJF(arr));
    }
}

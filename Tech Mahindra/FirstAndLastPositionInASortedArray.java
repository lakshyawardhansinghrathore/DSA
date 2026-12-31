import java.util.*;
/*
int[] arr = {5, 7, 7, 8, 8, 8, 10};
int target = 8;
Output: [3, 5]
*/
class Solution1{
    public static int[] searchRange(int[] arr, int target){
        int first = -1;
        int last = -1;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                if(first == -1){
                    first = i;
                }
                last = i;
            }
        }
        return new int[]{first,last};
    }
}

class Solution2{
    public static int firstOccurance(int[] arr, int target){
        int low = 0;
        int high = arr.length - 1;
        int first = -1;

        while(low <= high){
            int mid = low + (high - low)/2;

            if(arr[mid] == target){
                first = mid;

                high = mid - 1;
            }

            else if(arr[mid] < target){
                low = mid + 1;
            }

            else{
                high = mid - 1;
            }
        }
        return first;
    }
    public static int lastOccurrence(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;
        int last = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {

                last = mid;

                low = mid + 1;
            }

            else if (arr[mid] < target) {

                low = mid + 1;
            }

            else {

                high = mid - 1;
            }
        }

        return last;
    }
}
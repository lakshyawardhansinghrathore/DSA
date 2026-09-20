// Number Of Intersecting Intervals Pair
import java.util.*;

public class NumberOfIntersectingIntervalsPairI{
    public static void main(String[] args){
        int[][] intervals = {
                            {1,5},
                            {2,4},
                            {3,6}
        };
        System.out.println(NSE(intervals));
    }

    public static int NSE(int[][] intervals){
        int count = 0;

        for(int i = 0; i < intervals.length; i++){
            for(int j = i + 1; j < intervals.length; j++){
                if(Math.max(intervals[i][0] , intervals[j][0]) <= Math.min(intervals[i][1], intervals[j][1])){
                    count++;
                }
            }
        }
        return count;
    }
}

//OPtimal Approach
public long countIntersectingIntervals(int[][] intervals) {
        int n = intervals.length;

        long totalPairs = (long) n * (n - 1) / 2;

        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        long nonInP = 0;

        for(int i = 0; i < n; i++){
            int end_i = intervals[i][1];
            int left = i + 1;
            int right = n;

            while(left < right){
                int mid = left + (right - left)/2;
                if(intervals[mid][0] > end_i){
                    right = mid;
                }
                else{
                    left = mid + 1;
                }
            }

            nonInP += (n - left);
        }
        return totalPairs - nonInP;
    }

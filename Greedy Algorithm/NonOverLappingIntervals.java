import java.util.*;

public class NonOverLappingIntervals {
    public int eraseIntervals(int[][] intervals){
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));

        int remove = 0;
        int prevEnd = intervals[0][1];

        for(int i= 1; i < intervals.length; i++){
            if(intervals[i][0] < prevEnd){
                remove++;

                prevEnd = Math.min(prevEnd, intervals[i][1]);
            }else{
                prevEnd = intervals[i][1];
            }
        }
        return remove;
    }

    public static void main(String[] args) {
        NonOverLappingIntervals obj = new NonOverLappingIntervals();

        int[][] interval = {{1,2},{1,3},{2,3},{3,4}};
        System.out.println(obj.eraseIntervals(interval));
    }
}

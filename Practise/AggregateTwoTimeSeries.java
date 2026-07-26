import java.util.*;
public class AggregateTwoTimeSeries {

    public static List<List<Integer>> function(int[][] series1, int[][] series2){
        List<List<Integer>> resultList = new ArrayList<>();
        int p1 =0;
        int p2 = 0;
        int n = series1.length;
        int m = series2.length;

        while(p1 < n || p2 < m){
            int time1 = (p1 < n) ? series1[p1][0] : Integer.MAX_VALUE;
            int time2 = (p2 < m) ? series2[p2][0] : Integer.MAX_VALUE;

            int currentTimestamp = Math.min(time1, time2);

            int v1 = (p1 < n) ? series1[p1][1] : 0;
            int v2 = (p2 < m) ? series2[p2][1] : 0;

            resultList.add(Arrays.asList(currentTimestamp , v1 + v2));

            if(p1 < n && series1[p1][0] == currentTimestamp){
                p1++;
            }
            if(p2 < m && series2[p2][0] == currentTimestamp){
                p2++;
            }

        }
        return resultList;
    }
    
    
}

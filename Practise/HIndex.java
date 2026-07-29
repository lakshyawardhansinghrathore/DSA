import java.util.*;

class HIndex {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);
        int num = 0;
        int count = 0;

        for(int i = citations.length - 1; i >= 0; i--){
            if(citations[i] > num){
                count++;
                num++;
            }else{
                break;
            }
        }
        return count;
    }
}
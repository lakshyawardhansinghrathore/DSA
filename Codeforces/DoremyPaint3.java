import java.util.*;

public class DoremyPaint3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testcases = sc.nextInt();
        while(testcases-- > 0){
            int n = sc.nextInt();
            int arr[] = new int[n];
            HashMap<Integer, Integer> map = new HashMap<>();

            for(int i = 0; i < n; i++){
                arr[i] = sc.nextInt();
                map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
            }

            boolean ans;
            if(map.size() == 1){
                ans = true;
            }else if(map.size() == 2){
                int[] count = new int[2];
                int idx = 0;
                for(int c : map.values()) count[idx++] = c;
                int need = (n+1)/2;
                int maxCount = Math.max(count[0], count[1]);
                ans = (maxCount == need);
            }else{
                ans = false;
            }
            System.out.println(ans ? "Yes" : "No");

        }
    }
}
import java.io.BufferedReader;
import java.util.*;
public class Desorting {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        while(t-- > 0){
            int n = Integer.parseint(br.readLine().trim());
            StringTokenizer st = new StringTokenizer(br.readLine());
            int prev = Integer.parseInt(st.nextToken());
            int min = Integer.MAX_VALUE;
            for(int i = 1; i < n; i++){
                int cur = Integer.parseInt(st.nextToken());
                min = Math.min(min, cur - prev);
                prev = cur;
            }
            sb.append(min < 0 ? 0 : min/ 2 + 1).append('\n');
        }
        System.out.print(sb);
    }
}

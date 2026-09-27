import java.util.*;

public class DontTryToCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testcases = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while (testcases-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            String x = sc.next();
            String s = sc.next();

            StringBuilder cur = new StringBuilder(x);
            int count = 0;
            int threshold = n + m - 1; 
            int ans = -1;

            while (true) {
                if (cur.indexOf(s) >= 0) {
                    ans = count;
                    break;
                }
                if (cur.length() >= threshold) break; 
                cur.append(cur);
                count++;
            }
            out.append(ans).append('\n');
        }
        System.out.print(out);
    }
}
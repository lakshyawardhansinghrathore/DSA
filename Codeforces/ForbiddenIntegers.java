import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class ForbiddenIntegers{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            int x = Integer.parseInt(st.nextToken());

            if (x != 1) {
                sb.append("YES\n").append(n).append('\n');
                for (int i = 0; i < n; i++) sb.append("1 ");
                sb.append('\n');
            } else if (k == 1 || (k == 2 && n % 2 == 1) || n == 1) {
                sb.append("NO\n");
            } else if (n % 2 == 0) {
                sb.append("YES\n").append(n / 2).append('\n');
                for (int i = 0; i < n / 2; i++) sb.append("2 ");
                sb.append('\n');
            } else {
                // k >= 3, n odd, n >= 3
                sb.append("YES\n").append((n - 3) / 2 + 1).append('\n');
                sb.append("3 ");
                for (int i = 0; i < (n - 3) / 2; i++) sb.append("2 ");
                sb.append('\n');
            }
        }
        System.out.print(sb);
    }
}
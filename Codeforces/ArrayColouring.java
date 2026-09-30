import java.io.*;
import java.util.*;

public class ArrayColouring{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            StringTokenizer st = new StringTokenizer(br.readLine());
            int parity = 0;
            for (int i = 0; i < n; i++) {
                parity ^= Integer.parseInt(st.nextToken()) & 1;
            }
            sb.append(parity == 0 ? "YES" : "NO").append('\n');
        }
        System.out.print(sb);
    }
}
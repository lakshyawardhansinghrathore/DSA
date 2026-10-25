
import java.util.*;

public class Jellyfish {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int n = sc.nextInt();

            long ans = b;

            while (n-- > 0) {
                int val = sc.nextInt();
                ans += Math.min(val, a - 1);
            }

            System.out.println(ans);
        }
        sc.close();
    }
}

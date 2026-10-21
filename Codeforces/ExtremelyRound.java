import java.util.*;

public class ExtremelyRound {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int ans = 0;

            for (int place = 1; place <= n; place *= 10) {
                for (int digit = 1; digit <= 9; digit++) {
                    int num = digit * place;

                    if (num <= n) {
                        ans++;
                    }
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
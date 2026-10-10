import java.util.*;

public class OneAnsTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int totalTwos = 0;
            for (int x : arr) {
                if (x == 2) {
                    totalTwos++;
                }
            }

            int leftTwos = 0;
            int ans = -1;

            for (int k = 1; k < n; k++) {
                if (arr[k - 1] == 2) {
                    leftTwos++;
                }

                int rightTwos = totalTwos - leftTwos;

                if (leftTwos == rightTwos) {
                    ans = k;
                    break;
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
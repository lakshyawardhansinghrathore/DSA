import java.util.Scanner;

public class WalkingMaster {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            long x1 = sc.nextLong();
            long y1 = sc.nextLong();
            long x2 = sc.nextLong();
            long y2 = sc.nextLong();

            long diagonal = y2 - y1;

            if (diagonal < 0) {
                System.out.println(-1);
                continue;
            }

            long left = x1 + diagonal - x2;

            if (left < 0) {
                System.out.println(-1);
            } else {
                System.out.println(diagonal + left);
            }
        }

        sc.close();
    }
}

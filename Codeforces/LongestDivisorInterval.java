import java.util.*;
public class LongestDivisorInterval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- > 0){
            long n = sc.nextLong();
            int ans = 1;

            for(int i = 1; i <= 50; i++){
                int len = 0;
                while(n % ( i + len) == 0){
                    len++;
                }
                ans = Math.max(ans, len);
            }
            System.out.println(ans);
        }
    }
}

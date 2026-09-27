import java.util.*;

public class SauSaGeBank{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int testcases = sc.nextInt();
        while(testcases-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();

            int val = n - k + 1;
            int ans = 0;
            if(val != 0){
                ans += Math.pow(2, val);
            }


            ans += (k - 1)* 2;

            System.out.println(ans);
        }
    }
}
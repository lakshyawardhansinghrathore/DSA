import java.util.*;

public class BlankSpace{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int ans = Integer.MIN_VALUE;
            int count = 0;
            while(n-- > 0){
                int val = sc.nextInt();
                if(val == 0){
                    count++;
                    ans = Math.max(ans, count);
                }else{
                    count = 0;
                }
            }
            System.out.println(ans);
        }
    }
}
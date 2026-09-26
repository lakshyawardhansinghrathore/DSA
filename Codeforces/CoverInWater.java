import java.util.*;

public class CoverInWater{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int testcases = sc.nextInt();

        while(testcases-- > 0){
            int n = sc.nextInt();
            int maxCount = Integer.MIN_VALUE;
            String s = sc.next();
            int count = 0;
            for(int i = 0; i < n; i++){
                char ch = s.charAt(i);
                if(ch == '.'){
                    count++;
                    maxCount = Math.max(count, maxCount);
                }else{
                    count = 0;
                }
            }

            if(maxCount  >= 3){
                System.out.println(2);
                continue;
            }
            
            int ans = 0;
            for(int i= 0; i < n; i++){
                char ch = s.charAt(i);
                if(ch == '.'){
                    ans++;
                }
            }
            System.out.println(ans);
        }
    }
}
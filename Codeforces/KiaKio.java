import java.util.*;
public class KiaKio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testcases = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        int k = 100;

        while(testcases-- > 0){
            int n = sc.nextInt();

            long[] arr = new long[n];

            for(int i = 0; i < n; i++){
                arr[i] = sc.nextLong();
            }

            HashMap<Long,Integer> cnt = new HashMap<>();
            for(int i = 0; i < n; i++){
                long v = arr[i];
                for(int t = 0; t < k; t++){
                    v = digitSqSum(v);
                }
                cnt.merge(v, 1, Integer::sum);
            }

            long ans = 0;
            for(int c : cnt.values()){
                ans += (long) c * (c - 1)/2;
            }
            sb.append(ans).append('\n');
        }
        System.out.println(sb);
    }

    static int digitSqSum(long x){
        int sum = 0;
        while(x > 0){
            long d = x % 10;
            sum += d * d;
            x /= 10;
        }
        return sum;
    }
}

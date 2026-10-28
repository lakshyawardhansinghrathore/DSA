import java.util.*;
public class BalancedRound {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();

            int arr[] = new int[n];
            for(int i = 0; i < n; i++){
                arr[i] = sc.nextInt();
            }

            Arrays.sort(arr);

            int current = 1;
            int maxGroup = 1;

            for(int i = 1; i < n; i++){
                if(arr[i] - arr[i - 1] <= k){
                    current++;
                }else{
                    current = 1;
                }
                maxGroup = Math.max(maxGroup, current);
            }
            System.out.println(n - maxGroup);
        }
    }
}

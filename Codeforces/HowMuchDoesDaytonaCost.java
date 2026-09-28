import java.util.*;
public class HowMuchDoesDaytonaCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testcases = sc.nextInt();

        while(testcases-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            
            int arr[] = new int[n];
            for(int i = 0; i < n; i++){
                arr[i] = sc.nextInt();
            }

            boolean found = false;
            for(int i = 0; i < n; i++){
                if(arr[i] == k){
                    found = true;
                    break;
                } 
            }
            System.out.println(found ? "YES" : "NO");
        }
    }
}

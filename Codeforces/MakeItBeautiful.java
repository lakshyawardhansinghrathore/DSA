import java.util.*;

public class MakeItBeautiful{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int[] arr = new int[n];

            for(int i = 0; i < n; i++){
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);

            if(n > 1 && arr[0] == arr[n - 1]){
                System.out.println("NO");
                continue;
            }

            System.out.println("YES");

            System.out.println(arr[n-1] + " ");

            for(int i = 0; i < n - 1; i++){
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }
}
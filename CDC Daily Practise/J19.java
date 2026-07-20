import java.util.*;

public class J19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        int n = sc.nextInt();
        int target = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }


        
        int count = 0;

        
        for (int left = 0; left < n - 1; left++) {
            for (int right = left + 1; right < n; right++) {
                int difference = arr[left] - arr[right];
                
                if (Math.abs(difference) == target) {
                    count++;
                }
            }
        }

        System.out.println(count);
    }
}




 class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read input
        int n = sc.nextInt();
        int target = sc.nextInt();

        int[] arr = new int[n];
        HashSet<Integer> set = new HashSet<>();
    
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            set.add(arr[i]);
        }

        int count = 0;

       
        for (int i = 0; i < n; i++) {
            if (set.contains(arr[i] + target)) {
                count++;
            }
        }

        System.out.println(count);
    }
}

import java.util.Scanner;

public class ProductOfArrayExceptSelf {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take array input
        String input = sc.nextLine();

        String[] values = input.trim().split("\\s+");

        int[] arr = new int[values.length];

        for (int i = 0; i < values.length; i++) {
            arr[i] = Integer.parseInt(values[i]);
        }

        int n = arr.length;

        int[] result = new int[n];

        // Prefix product
        int prefix = 1;

        for (int i = 0; i < n; i++) {

            result[i] = prefix;

            prefix = prefix * arr[i];
        }

        // Suffix product
        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {

            result[i] = result[i] * suffix;

            suffix = suffix * arr[i];
        }

        // Print result
        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }

        sc.close();
    }
}

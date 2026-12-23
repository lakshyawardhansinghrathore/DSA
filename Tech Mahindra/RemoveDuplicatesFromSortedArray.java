
import java.util.Scanner;

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take array input
        String input = sc.nextLine();

        String[] values = input.trim().split("\\s+");

        int[] arr = new int[values.length];

        for (int i = 0; i < values.length; i++) {
            arr[i] = Integer.parseInt(values[i]);
        }

        // Remove duplicates
        int index = 0;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] != arr[index]) {
                index++;
                arr[index] = arr[i];
            }
        }

        // Print unique elements
        for (int i = 0; i <= index; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}

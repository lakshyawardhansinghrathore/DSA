
import java.util.Scanner;

public class SecondLargestElement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take array input
        String input = sc.nextLine();

        String[] values = input.trim().split("\\s+");

        int[] arr = new int[values.length];

        for (int i = 0; i < values.length; i++) {
            arr[i] = Integer.parseInt(values[i]);
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {

                secondLargest = largest;
                largest = arr[i];

            } 
            else if (arr[i] > secondLargest && arr[i] < largest) {

                secondLargest = arr[i];

            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("Second largest element does not exist");
        } else {
            System.out.println("Second largest: " + secondLargest);
        }

        sc.close();
    }
}


import java.util.Scanner;

public class MergeTwoSortedArrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // First array input
        String input1 = sc.nextLine();
        String[] values1 = input1.trim().split("\\s+");

        int[] arr1 = new int[values1.length];

        for (int i = 0; i < values1.length; i++) {
            arr1[i] = Integer.parseInt(values1[i]);
        }

        // Second array input
        String input2 = sc.nextLine();
        String[] values2 = input2.trim().split("\\s+");

        int[] arr2 = new int[values2.length];

        for (int i = 0; i < values2.length; i++) {
            arr2[i] = Integer.parseInt(values2[i]);
        }

        // Create merged array
        int[] result = new int[arr1.length + arr2.length];

        int i = 0;
        int j = 0;
        int k = 0;

        // Merge both arrays
        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j]) {
                result[k++] = arr1[i++];
            } else {
                result[k++] = arr2[j++];
            }
        }

        // Copy remaining elements of first array
        while (i < arr1.length) {
            result[k++] = arr1[i++];
        }

        // Copy remaining elements of second array
        while (j < arr2.length) {
            result[k++] = arr2[j++];
        }

        // Print merged array
        for (int x = 0; x < result.length; x++) {
            System.out.print(result[x] + " ");
        }

        sc.close();
    }
}



class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // First array
        String[] a = sc.nextLine().trim().split("\\s+");
        int[] arr1 = new int[a.length];

        for (int x = 0; x < a.length; x++) {
            arr1[x] = Integer.parseInt(a[x]);
        }

        // Second array
        String[] b = sc.nextLine().trim().split("\\s+");
        int[] arr2 = new int[b.length];

        for (int x = 0; x < b.length; x++) {
            arr2[x] = Integer.parseInt(b[x]);
        }

        // Two pointers
        int i = 0;
        int j = 0;

        ArrayList<Integer> result = new ArrayList<>();

        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j]) {
                result.add(arr1[i]);
                i++;
            } else {
                result.add(arr2[j]);
                j++;
            }
        }

        // Remaining elements
        while (i < arr1.length) {
            result.add(arr1[i]);
            i++;
        }

        while (j < arr2.length) {
            result.add(arr2[j]);
            j++;
        }

        System.out.println(result);

        sc.close();
    }
}

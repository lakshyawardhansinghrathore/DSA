
import java.util.Scanner;

public class CheckDuplicates {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take array input
        String input = sc.nextLine();

        String[] values = input.trim().split("\\s+");

        int[] arr = new int[values.length];

        for (int i = 0; i < values.length; i++) {
            arr[i] = Integer.parseInt(values[i]);
        }

        boolean duplicate = false;

        // Check duplicates
        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                break;
            }
        }

        System.out.println(duplicate);

        sc.close();
    }
}



class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        String[] values = input.trim().split("\\s+");

        HashSet<Integer> set = new HashSet<>();

        boolean duplicate = false;

        for (int i = 0; i < values.length; i++) {

            int num = Integer.parseInt(values[i]);

            if (set.contains(num)) {
                duplicate = true;
                break;
            }

            set.add(num);
        }

        System.out.println(duplicate);

        sc.close();
    }
}


import java.util.*;

public class SubarraySumEqualsK {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take array input
        String input = sc.nextLine();

        String[] values = input.trim().split("\\s+");

        int[] arr = new int[values.length];

        for (int i = 0; i < values.length; i++) {
            arr[i] = Integer.parseInt(values[i]);
        }

        // Take target
        int k = sc.nextInt();

        // Prefix Sum + HashMap
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            prefixSum += arr[i];

            if (map.containsKey(prefixSum - k)) {
                count += map.get(prefixSum - k);
            }

            map.put(prefixSum,
                    map.getOrDefault(prefixSum, 0) + 1);
        }

        System.out.println("Total subarrays: " + count);

        sc.close();
    }
}

import java.util.*;

public class Chemistry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();

            HashMap<Character, Integer> map = new HashMap<>();

            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }

            int oddPair = 0;

            for (int count : map.values()) {
                if (count % 2 != 0) {
                    oddPair++;
                }
            }

            System.out.println(oddPair <= k + 1 ? "YES" : "NO");
        }

        sc.close();
    }
}

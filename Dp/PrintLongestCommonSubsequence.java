import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeSet;

public class Solution {

    public ArrayList<String> allLCS(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        int[][] dp = new int[m + 1][n + 1];

        // LCS length DP
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        HashMap<String, TreeSet<String>> memo = new HashMap<>();

        TreeSet<String> result = solve(s1, s2, m, n, dp, memo);

        return new ArrayList<>(result);
    }

    private TreeSet<String> solve(
            String s1,
            String s2,
            int i,
            int j,
            int[][] dp,
            HashMap<String, TreeSet<String>> memo) {

        if (i == 0 || j == 0) {
            TreeSet<String> base = new TreeSet<>();
            base.add("");
            return base;
        }

        String key = i + "," + j;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        TreeSet<String> result = new TreeSet<>();

        if (s1.charAt(i - 1) == s2.charAt(j - 1)) {

            TreeSet<String> prev =
                    solve(s1, s2, i - 1, j - 1, dp, memo);

            for (String str : prev) {
                result.add(str + s1.charAt(i - 1));
            }

        } else {

            if (dp[i - 1][j] == dp[i][j]) {
                result.addAll(
                    solve(s1, s2, i - 1, j, dp, memo)
                );
            }

            if (dp[i][j - 1] == dp[i][j]) {
                result.addAll(
                    solve(s1, s2, i, j - 1, dp, memo)
                );
            }
        }

        memo.put(key, result);

        return result;
    }
} {
    
}

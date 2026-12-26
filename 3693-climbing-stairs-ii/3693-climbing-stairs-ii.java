import java.util.Arrays;

class Solution {
    public int climbStairs(int n, int[] costs) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int j = 1; j <= n; j++) {
            int stepCost = costs[j - 1]; // costs is 1-indexed in problem description
            for (int jump = 1; jump <= 3; jump++) {
                int i = j - jump;
                if (i >= 0 && dp[i] != Integer.MAX_VALUE) {
                    dp[j] = Math.min(dp[j], dp[i] + stepCost + jump * jump);
                }
            }
        }

        return dp[n];
    }
}
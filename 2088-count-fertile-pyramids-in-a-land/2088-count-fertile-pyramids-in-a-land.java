class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int[][] flipped = new int[m][];
        for (int i = 0; i < m; i++) {
            flipped[i] = grid[m - 1 - i];
        }
        return countUpright(grid) + countUpright(flipped);
    }

    private int countUpright(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        for (int r = 0; r < m; r++) {
            System.arraycopy(grid[r], 0, dp[r], 0, n);
        }
        int total = 0;
        for (int r = m - 2; r >= 0; r--) {
            for (int c = 1; c < n - 1; c++) {
                if (dp[r][c] == 1 && dp[r + 1][c] >= 1) {
                    dp[r][c] = 1 + Math.min(dp[r + 1][c - 1], Math.min(dp[r + 1][c], dp[r + 1][c + 1]));
                    total += dp[r][c] - 1;
                }
            }
        }
        return total;
    }
}

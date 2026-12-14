class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid) + count(flip(grid));
    }

    private int[][] flip(int[][] g) {
        int m = g.length;
        int[][] r = new int[m][];
        for (int i = 0; i < m; i++) r[i] = g[m - 1 - i];
        return r;
    }

    private int count(int[][] g) {
        int m = g.length, n = g[0].length, res = 0;
        int[][] dp = new int[m][n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 0) continue;
                if (i == m - 1 || j == 0 || j == n - 1) dp[i][j] = 1;
                else dp[i][j] = Math.min(dp[i + 1][j - 1],
                                Math.min(dp[i + 1][j], dp[i + 1][j + 1])) + 1;
                res += dp[i][j] - 1;
            }
        }
        return res;
    }
}
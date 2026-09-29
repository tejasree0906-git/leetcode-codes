class Solution {
    public boolean hasValidPath(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        if ((m + n) % 2 == 0) return false;
        if (grid[0][0] == ')' || grid[m - 1][n - 1] == '(') return false;

        int maxBal = m + n;
        // dp[i][j][b] = true if balance b is reachable at (i,j) by some real path
        boolean[][][] dp = new boolean[m][n][maxBal + 1];
        dp[0][0][1] = true;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) continue;
                int delta = grid[i][j] == '(' ? 1 : -1;
                for (int b = 0; b <= maxBal; b++) {
                    boolean reachable = (i > 0 && dp[i - 1][j][b]) || (j > 0 && dp[i][j - 1][b]);
                    if (reachable) {
                        int nb = b + delta;
                        if (nb >= 0 && nb <= maxBal) dp[i][j][nb] = true;
                    }
                }
            }
        }
        return dp[m - 1][n - 1][0];
    }
}
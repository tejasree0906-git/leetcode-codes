class Solution {
    public boolean hasValidPath(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        // Path length m+n-1 must be even for equal '(' and ')'
        if ((m + n) % 2 == 0) return false;
        if (grid[0][0] == ')' || grid[m - 1][n - 1] == '(') return false;

        int maxBal = m + n; // safe upper bound on any reachable balance
        // dp[i][j][b] = true if balance b is achievable by SOME real,
        // always-non-negative path from (0,0) to (i,j).
        // This tracks the exact reachable set -- no contiguity assumed.
        boolean[][][] dp = new boolean[m][n][maxBal + 1];
        dp[0][0][1] = true; // grid[0][0] is '(' (checked above)

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) continue;
                int delta = grid[i][j] == '(' ? 1 : -1;
                for (int b = 0; b <= maxBal; b++) {
                    boolean reachable = (i > 0 && dp[i - 1][j][b])
                                     || (j > 0 && dp[i][j - 1][b]);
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
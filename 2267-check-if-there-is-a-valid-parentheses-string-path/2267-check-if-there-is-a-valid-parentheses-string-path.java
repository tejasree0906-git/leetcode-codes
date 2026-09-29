class Solution {
    public boolean hasValidPath(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        if ((m + n - 1) % 2 != 0) return false; // odd length can't be balanced
        if (grid[0][0] == ')' || grid[m-1][n-1] == '(') return false;

        // dp[i][j] = set of balances reachable at (i,j), indexed by balance value
        boolean[][][] dp = new boolean[m][n][m + n];
        dp[0][0][1] = true; // '(' gives balance 1

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) continue;
                int delta = grid[i][j] == '(' ? 1 : -1;
                for (int b = 0; b < m + n - 1; b++) {
                    boolean fromUp = i > 0 && dp[i-1][j][b];
                    boolean fromLeft = j > 0 && dp[i][j-1][b];
                    if (fromUp || fromLeft) {
                        int nb = b + delta;
                        if (nb >= 0 && nb < m + n) dp[i][j][nb] = true;
                    }
                }
            }
        }
        return dp[m-1][n-1][0];
    }
}
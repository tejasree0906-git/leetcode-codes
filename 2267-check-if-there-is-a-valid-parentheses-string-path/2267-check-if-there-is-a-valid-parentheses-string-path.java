class Solution {
    public boolean hasValidPath(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        if ((m + n) % 2 == 0) return false;
        if (grid[0][0] == ')' || grid[m - 1][n - 1] == '(') return false;

        int maxBal = m + n;
        boolean[][] prev = new boolean[n][maxBal + 1];
        prev[0][1] = true;

        for (int i = 0; i < m; i++) {
            boolean[][] cur = new boolean[n][maxBal + 1];
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) { cur[0][1] = true; continue; }
                int delta = grid[i][j] == '(' ? 1 : -1;
                for (int b = 0; b <= maxBal; b++) {
                    boolean reachable = (i > 0 && prev[j][b]) || (j > 0 && cur[j - 1][b]);
                    if (reachable) {
                        int nb = b + delta;
                        if (nb >= 0 && nb <= maxBal) cur[j][nb] = true;
                    }
                }
            }
            prev = cur;
        }
        return prev[n - 1][0];
    }
}
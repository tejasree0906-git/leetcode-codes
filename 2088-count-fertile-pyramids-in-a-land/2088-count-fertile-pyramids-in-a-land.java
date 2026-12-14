class Solution {
    public int countPyramids(int[][] g) {
        int m = g.length, n = g[0].length, res = 0;
        int[][] a = new int[m][n];   // pyramid, filled bottom to top
        int[][] b = new int[m][n];   // inverse pyramid, filled top to bottom
        for (int i = 0; i < m; i++) {
            int r = m - 1 - i;
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 1) {
                    b[i][j] = (i == 0 || j == 0 || j == n - 1) ? 1
                        : Math.min(b[i - 1][j - 1], Math.min(b[i - 1][j], b[i - 1][j + 1])) + 1;
                    res += b[i][j] - 1;
                }
                if (g[r][j] == 1) {
                    a[r][j] = (r == m - 1 || j == 0 || j == n - 1) ? 1
                        : Math.min(a[r + 1][j - 1], Math.min(a[r + 1][j], a[r + 1][j + 1])) + 1;
                    res += a[r][j] - 1;
                }
            }
        }
        return res;
    }
}
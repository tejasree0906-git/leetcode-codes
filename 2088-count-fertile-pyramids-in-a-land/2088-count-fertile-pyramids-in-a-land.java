class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid, true) + count(grid, false);
    }

    private int count(int[][] g, boolean up) {
        int m = g.length, n = g[0].length, res = 0;
        int[] prev = new int[n], cur = new int[n];
        for (int t = 0; t < m; t++) {
            int i = up ? m - 1 - t : t;      // process from the base toward the apex
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 0) { cur[j] = 0; continue; }
                if (t == 0 || j == 0 || j == n - 1) cur[j] = 1;
                else cur[j] = Math.min(prev[j - 1], Math.min(prev[j], prev[j + 1])) + 1;
                res += cur[j] - 1;
            }
            int[] tmp = prev; prev = cur; cur = tmp;
        }
        return res;
    }
}
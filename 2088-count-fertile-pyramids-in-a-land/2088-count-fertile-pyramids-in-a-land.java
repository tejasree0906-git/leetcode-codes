class Solution {
    public int countPyramids(int[][] g) {
        int m = g.length, n = g[0].length, res = 0;
        int[] up = new int[n], down = new int[n];
        int[] L = new int[n], R = new int[n];

        for (int i = 0; i < m; i++) {                  // pyramids: top to bottom
            runs(g[i], L, R, n);
            for (int j = 0; j < n; j++) {
                up[j] = g[i][j] == 0 ? 0 : Math.min(Math.min(L[j], R[j]), up[j] + 1);
                res += Math.max(0, up[j] - 1);
            }
        }
        for (int i = m - 1; i >= 0; i--) {             // inverse: bottom to top
            runs(g[i], L, R, n);
            for (int j = 0; j < n; j++) {
                down[j] = g[i][j] == 0 ? 0 : Math.min(Math.min(L[j], R[j]), down[j] + 1);
                res += Math.max(0, down[j] - 1);
            }
        }
        return res;
    }

    private void runs(int[] row, int[] L, int[] R, int n) {
        for (int j = 0; j < n; j++) L[j] = row[j] == 0 ? 0 : (j > 0 ? L[j - 1] : 0) + 1;
        for (int j = n - 1; j >= 0; j--) R[j] = row[j] == 0 ? 0 : (j + 1 < n ? R[j + 1] : 0) + 1;
    }
}
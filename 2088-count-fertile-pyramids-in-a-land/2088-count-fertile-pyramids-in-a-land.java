class Solution {
    public int countPyramids(int[][] g) {
        int m = g.length, n = g[0].length;
        int[][] pre = new int[m][n + 1];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++) pre[i][j + 1] = pre[i][j] + g[i][j];

        int res = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 0) continue;
                res += extend(pre, i, j, 1, m, n);    // pyramid, grows downward
                res += extend(pre, i, j, -1, m, n);   // inverse, grows upward
            }
        }
        return res;
    }

    private int extend(int[][] pre, int r, int c, int dir, int m, int n) {
        int cnt = 0;
        for (int k = 1; ; k++) {
            int i = r + dir * k;
            int lo = c - k, hi = c + k;
            if (i < 0 || i >= m || lo < 0 || hi >= n) break;
            if (pre[i][hi + 1] - pre[i][lo] != hi - lo + 1) break;
            cnt++;                                     // height k+1 is valid
        }
        return cnt;
    }
}
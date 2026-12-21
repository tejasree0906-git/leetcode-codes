class Solution {
    private char[] a, b;
    private int n, m;
    private byte[][][] memo;               // 0 = unknown, 1 = true, 2 = false
    private static final int O = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray(); b = s2.toCharArray();
        n = a.length; m = b.length;
        memo = new byte[n + 1][m + 1][2000];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) return diff == 0;
        if (memo[i][j][diff + O] != 0) return memo[i][j][diff + O] == 1;

        boolean res = false;
        if (diff == 0) {
            if (i < n && a[i] <= '9') {
                int num = 0;
                for (int k = i; k < n && k < i + 3 && a[k] <= '9' && !res; k++) {
                    num = num * 10 + (a[k] - '0');
                    res = dfs(k + 1, j, num);
                }
            }
            if (!res && j < m && b[j] <= '9') {
                int num = 0;
                for (int k = j; k < m && k < j + 3 && b[k] <= '9' && !res; k++) {
                    num = num * 10 + (b[k] - '0');
                    res = dfs(i, k + 1, -num);
                }
            }
            if (!res && i < n && j < m && a[i] > '9' && a[i] == b[j]) {
                res = dfs(i + 1, j + 1, 0);
            }
        } else if (diff > 0) {
            if (j < m) {
                if (b[j] <= '9') {
                    int num = 0;
                    for (int k = j; k < m && k < j + 3 && b[k] <= '9' && !res; k++) {
                        num = num * 10 + (b[k] - '0');
                        res = dfs(i, k + 1, diff - num);
                    }
                } else res = dfs(i, j + 1, diff - 1);
            }
        } else {
            if (i < n) {
                if (a[i] <= '9') {
                    int num = 0;
                    for (int k = i; k < n && k < i + 3 && a[k] <= '9' && !res; k++) {
                        num = num * 10 + (a[k] - '0');
                        res = dfs(k + 1, j, diff + num);
                    }
                } else res = dfs(i + 1, j, diff + 1);
            }
        }
        memo[i][j][diff + O] = (byte) (res ? 1 : 2);
        return res;
    }
}
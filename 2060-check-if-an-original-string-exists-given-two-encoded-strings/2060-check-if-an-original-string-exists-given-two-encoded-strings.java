import java.util.*;

class Solution {
    private char[] a, b;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray(); b = s2.toCharArray();
        n = a.length; m = b.length;
        final int O = 1000;
        boolean[][][] seen = new boolean[n + 1][m + 1][2000];
        Deque<int[]> q = new ArrayDeque<>();
        q.add(new int[]{0, 0, 0});
        seen[0][0][O] = true;

        List<int[]> nxt = new ArrayList<>();
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int i = cur[0], j = cur[1], d = cur[2];
            if (i == n && j == m && d == 0) return true;

            nxt.clear();
            next(i, j, d, nxt);
            for (int[] s : nxt) {
                if (!seen[s[0]][s[1]][s[2] + O]) {
                    seen[s[0]][s[1]][s[2] + O] = true;
                    q.add(s);
                }
            }
        }
        return false;
    }

    private void next(int i, int j, int d, List<int[]> out) {
        if (d == 0) {
            if (i < n && a[i] <= '9') {
                int num = 0;
                for (int k = i; k < n && k < i + 3 && a[k] <= '9'; k++) {
                    num = num * 10 + (a[k] - '0');
                    out.add(new int[]{k + 1, j, num});
                }
            }
            if (j < m && b[j] <= '9') {
                int num = 0;
                for (int k = j; k < m && k < j + 3 && b[k] <= '9'; k++) {
                    num = num * 10 + (b[k] - '0');
                    out.add(new int[]{i, k + 1, -num});
                }
            }
            if (i < n && j < m && a[i] > '9' && a[i] == b[j]) out.add(new int[]{i + 1, j + 1, 0});
        } else if (d > 0) {
            if (j < m) {
                if (b[j] <= '9') {
                    int num = 0;
                    for (int k = j; k < m && k < j + 3 && b[k] <= '9'; k++) {
                        num = num * 10 + (b[k] - '0');
                        out.add(new int[]{i, k + 1, d - num});
                    }
                } else out.add(new int[]{i, j + 1, d - 1});
            }
        } else {
            if (i < n) {
                if (a[i] <= '9') {
                    int num = 0;
                    for (int k = i; k < n && k < i + 3 && a[k] <= '9'; k++) {
                        num = num * 10 + (a[k] - '0');
                        out.add(new int[]{k + 1, j, d + num});
                    }
                } else out.add(new int[]{i + 1, j, d + 1});
            }
        }
    }
}
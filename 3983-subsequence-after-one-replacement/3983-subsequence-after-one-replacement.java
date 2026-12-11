import java.util.*;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        int[][] nxt = new int[m + 1][26];
        Arrays.fill(nxt[m], m);
        for (int p = m - 1; p >= 0; p--) {
            nxt[p] = nxt[p + 1].clone();
            nxt[p][t.charAt(p) - 'a'] = p;
        }

        final int INF = m + 1;
        int f0 = 0;      // min chars of t consumed, no replacement used
        int f1 = INF;    // min chars of t consumed, replacement already used

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';

            int n0 = (f0 <= m && nxt[f0][c] < m) ? nxt[f0][c] + 1 : INF;
            int keep = (f1 <= m && nxt[f1][c] < m) ? nxt[f1][c] + 1 : INF;
            int replace = (f0 < m) ? f0 + 1 : INF;   // s[i] becomes whatever t[f0] is

            f0 = n0;
            f1 = Math.min(keep, replace);
            if (f0 == INF && f1 == INF) return false;
        }
        return f0 <= m || f1 <= m;
    }
}
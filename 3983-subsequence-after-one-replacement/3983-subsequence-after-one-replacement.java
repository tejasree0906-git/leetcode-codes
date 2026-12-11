import java.util.*;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        int[][] nxt = new int[m + 1][26];   // first index >= p holding char c, else m
        Arrays.fill(nxt[m], m);
        for (int p = m - 1; p >= 0; p--) {
            nxt[p] = nxt[p + 1].clone();
            nxt[p][t.charAt(p) - 'a'] = p;
        }

        int[][] prv = new int[m + 1][26];   // last index < p holding char c, else -1
        Arrays.fill(prv[0], -1);
        for (int p = 1; p <= m; p++) {
            prv[p] = prv[p - 1].clone();
            prv[p][t.charAt(p - 1) - 'a'] = p - 1;
        }

        int[] L = new int[n + 1];
        int[] R = new int[n + 1];
        Arrays.fill(L, Integer.MAX_VALUE);
        Arrays.fill(R, -1);

        L[0] = 0;
        for (int i = 0; i < n; i++) {
            int idx = nxt[L[i]][s.charAt(i) - 'a'];
            if (idx == m) break;
            L[i + 1] = idx + 1;
        }

        R[n] = m;
        for (int i = n - 1; i >= 0; i--) {
            int idx = prv[R[i + 1]][s.charAt(i) - 'a'];
            if (idx < 0) break;
            R[i] = idx;
        }

        for (int i = 0; i < n; i++) {
            if (L[i] < R[i + 1]) return true;
        }
        return false;
    }
}
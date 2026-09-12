import java.util.*;

class Solution {
    public int[] maximumWeight(List<List<Integer>> intervals) {
        int n = intervals.size();
        int[][] iv = new int[n][3];
        for (int i = 0; i < n; i++) {
            List<Integer> row = intervals.get(i);
            iv[i][0] = row.get(0); iv[i][1] = row.get(1); iv[i][2] = row.get(2);
        }

        long[] keys = new long[n];
        for (int i = 0; i < n; i++) keys[i] = ((long) iv[i][0] << 32) | i;
        Arrays.sort(keys);

        long[] L = new long[n], R = new long[n], W = new long[n];
        int[] orig = new int[n];
        for (int i = 0; i < n; i++) {
            int o = (int) keys[i];
            L[i] = iv[o][0]; R[i] = iv[o][1]; W[i] = iv[o][2]; orig[i] = o;
        }

        int[] next = new int[n];
        for (int i = 0; i < n; i++) next[i] = upperBound(L, R[i]);

        int[] EMPTY_SEL = {0};

        long[][] dpW = new long[5][n + 1];
        int[][][] dpSel = new int[5][n + 1][];
        for (int i = 0; i <= n; i++) dpSel[0][i] = EMPTY_SEL;
        for (int k = 1; k <= 4; k++) dpSel[k][n] = EMPTY_SEL;

        for (int k = 1; k <= 4; k++) {
            long[] curW = dpW[k], prevW = dpW[k - 1];
            int[][] curSel = dpSel[k], prevSel = dpSel[k - 1];
            for (int i = n - 1; i >= 0; i--) {
                long skipW = curW[i + 1];
                int[] skipSel = curSel[i + 1];

                int pos = next[i];
                long pickW = W[i] + prevW[pos];
                int[] pickSel = insertSorted(prevSel[pos], orig[i]);

                if (better(pickW, pickSel, skipW, skipSel)) {
                    curW[i] = pickW; curSel[i] = pickSel;
                } else {
                    curW[i] = skipW; curSel[i] = skipSel;
                }
            }
        }

        int[] finalSel = dpSel[4][0];
        int cnt = finalSel[0];
        int[] ans = new int[cnt];
        System.arraycopy(finalSel, 1, ans, 0, cnt);
        return ans;
    }

    // sel[0] = count, sel[1..count] = sorted original indices
    private static int[] insertSorted(int[] base, int val) {
        int cnt = base[0];
        int[] res = new int[cnt + 2];
        int pos = 1;
        while (pos <= cnt && base[pos] < val) { res[pos] = base[pos]; pos++; }
        res[pos] = val;
        for (int t = pos + 1; t <= cnt + 1; t++) res[t] = base[t - 1];
        res[0] = cnt + 1;
        return res;
    }

    private static boolean better(long aw, int[] aSel, long bw, int[] bSel) {
        if (aw != bw) return aw > bw;
        int na = aSel[0], nb = bSel[0];
        int m = Math.min(na, nb);
        for (int t = 1; t <= m; t++) {
            if (aSel[t] != bSel[t]) return aSel[t] < bSel[t];
        }
        return na < nb;
    }

    private static int upperBound(long[] a, long target) {
        int lo = 0, hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (a[mid] > target) hi = mid; else lo = mid + 1;
        }
        return lo;
    }
}
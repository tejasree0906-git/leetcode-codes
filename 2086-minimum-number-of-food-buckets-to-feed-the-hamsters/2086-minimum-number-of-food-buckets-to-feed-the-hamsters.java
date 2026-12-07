import java.util.Arrays;

class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        final int INF = 1_000_000;
        int[][] dp = new int[2][2];
        for (int[] r : dp) Arrays.fill(r, INF);
        dp[0][0] = 0;

        for (int i = 0; i < n; i++) {
            int[][] nd = new int[2][2];
            for (int[] r : nd) Arrays.fill(r, INF);
            for (int p = 0; p < 2; p++) {
                for (int c = 0; c < 2; c++) {
                    if (dp[p][c] >= INF) continue;
                    for (int x = 0; x < 2; x++) {         // bucket at i?
                        if (x == 1 && hamsters.charAt(i) == 'H') continue;
                        if (i >= 1 && hamsters.charAt(i - 1) == 'H' && p == 0 && x == 0) continue;
                        nd[c][x] = Math.min(nd[c][x], dp[p][c] + x);
                    }
                }
            }
            dp = nd;
        }
        int ans = INF;
        for (int p = 0; p < 2; p++) {
            for (int c = 0; c < 2; c++) {
                if (hamsters.charAt(n - 1) == 'H' && p == 0) continue;
                ans = Math.min(ans, dp[p][c]);
            }
        }
        return ans >= INF ? -1 : ans;
    }
}
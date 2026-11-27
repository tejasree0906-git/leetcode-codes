class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int maxF = 0, minP = Integer.MAX_VALUE;
        for (int[] it : items) {
            maxF = Math.max(maxF, it[0]);
            minP = Math.min(minP, it[1]);
        }
        int[] cnt = new int[maxF + 1];
        for (int[] it : items) cnt[it[0]]++;
        int[] dp = new int[budget + 1];
        for (int[] it : items) {
            int f = it[0], p = it[1], g = -1; // -1 removes the item itself
            for (int m = f; m <= maxF; m += f) g += cnt[m];
            for (int b = budget; b >= p; b--) dp[b] = Math.max(dp[b], dp[b - p] + 1 + g);
        }
        int ans = 0;
        for (int s = 0; s <= budget; s++) ans = Math.max(ans, dp[s] + (budget - s) / minP);
        return ans;
    }
}
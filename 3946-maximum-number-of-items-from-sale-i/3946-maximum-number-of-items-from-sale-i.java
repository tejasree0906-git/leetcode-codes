class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length, minP = Integer.MAX_VALUE;
        int[] dp = new int[budget + 1];
        for (int i = 0; i < n; i++) {
            minP = Math.min(minP, items[i][1]);
            int g = 0;
            for (int j = 0; j < n; j++)
                if (j != i && items[j][0] % items[i][0] == 0) g++;
            int p = items[i][1];
            for (int b = budget; b >= p; b--) dp[b] = Math.max(dp[b], dp[b - p] + 1 + g);
        }
        int ans = 0;
        for (int s = 0; s <= budget; s++) ans = Math.max(ans, dp[s] + (budget - s) / minP);
        return ans;
    }
}
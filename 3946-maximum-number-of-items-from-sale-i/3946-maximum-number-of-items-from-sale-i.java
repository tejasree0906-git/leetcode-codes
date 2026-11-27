class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length, minP = Integer.MAX_VALUE;
        int[] gain = new int[n];
        for (int i = 0; i < n; i++) {
            minP = Math.min(minP, items[i][1]);
            for (int j = 0; j < n; j++)
                if (j != i && items[j][0] % items[i][0] == 0) gain[i]++;
        }
        int[][] dp = new int[n + 1][budget + 1];
        for (int i = 1; i <= n; i++) {
            int p = items[i - 1][1], val = 1 + gain[i - 1];
            for (int b = 0; b <= budget; b++) {
                dp[i][b] = dp[i - 1][b];
                if (b >= p) dp[i][b] = Math.max(dp[i][b], dp[i - 1][b - p] + val);
            }
        }
        int ans = 0;
        for (int s = 0; s <= budget; s++) ans = Math.max(ans, dp[n][s] + (budget - s) / minP);
        return ans;
    }
}
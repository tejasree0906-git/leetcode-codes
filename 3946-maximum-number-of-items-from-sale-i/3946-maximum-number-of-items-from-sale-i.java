import java.util.*;

class Solution {
    int n, minP;
    int[] price, val;
    int[][] memo;

    public int maximumSaleItems(int[][] items, int budget) {
        n = items.length;
        price = new int[n];
        val = new int[n];
        minP = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            price[i] = items[i][1];
            minP = Math.min(minP, price[i]);
            int g = 0;
            for (int j = 0; j < n; j++)
                if (j != i && items[j][0] % items[i][0] == 0) g++;
            val[i] = 1 + g;
        }
        memo = new int[n][budget + 1];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(0, budget);
    }

    private int solve(int i, int rem) {
        if (i == n) return rem / minP;
        if (memo[i][rem] != -1) return memo[i][rem];
        int best = solve(i + 1, rem);
        if (rem >= price[i])
            best = Math.max(best, val[i] + solve(i + 1, rem - price[i]));
        return memo[i][rem] = best;
    }
}
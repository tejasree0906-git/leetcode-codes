class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] f = new int[budget + 1];
        for (int i = 0; i < n; i++) {
            int g = 0;
            for (int j = 0; j < n; j++)
                if (j != i && items[j][0] % items[i][0] == 0) g++;
            int p = items[i][1];
            for (int b = budget; b >= p; b--) f[b] = Math.max(f[b], f[b - p] + 1 + g); // first copy + bonus
            for (int b = p; b <= budget; b++) f[b] = Math.max(f[b], f[b - p] + 1);     // extra copies
        }
        return f[budget];
    }
}
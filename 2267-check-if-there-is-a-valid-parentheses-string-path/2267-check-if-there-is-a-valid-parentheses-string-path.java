class Solution {
    public boolean hasValidPath(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        if ((m + n) % 2 == 0) return false;
        if (grid[0][0] == ')' || grid[m - 1][n - 1] == '(') return false;

        int maxBal = m + n;
        int words = (maxBal + 1 + 63) / 64;
        long[][][] dp = new long[m][n][words]; // each cell's reachable-balance set as a bitset

        dp[0][0][1 >> 6] = 1L << (1 & 63); // set bit 1

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) continue;
                long[] bits = new long[words];
                if (i > 0) for (int w = 0; w < words; w++) bits[w] |= dp[i - 1][j][w];
                if (j > 0) for (int w = 0; w < words; w++) bits[w] |= dp[i][j - 1][w];

                if (grid[i][j] == '(') {
                    // shift the whole set left by 1 (balance += 1)
                    long carry = 0;
                    for (int w = 0; w < words; w++) {
                        long newCarry = bits[w] >>> 63;
                        bits[w] = (bits[w] << 1) | carry;
                        carry = newCarry;
                    }
                } else {
                    // shift the whole set right by 1 (balance -= 1); bit -1 just vanishes (invalid, dropped)
                    long carry = 0;
                    for (int w = words - 1; w >= 0; w--) {
                        long newCarry = bits[w] & 1L;
                        bits[w] = (bits[w] >>> 1) | (carry << 63);
                        carry = newCarry;
                    }
                }
                dp[i][j] = bits;
            }
        }
        return (dp[m - 1][n - 1][0] & 1L) != 0; // balance 0 reachable?
    }
}
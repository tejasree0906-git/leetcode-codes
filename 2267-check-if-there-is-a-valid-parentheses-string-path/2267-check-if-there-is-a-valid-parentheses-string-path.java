class Solution {
    public boolean hasValidPath(char[][] grid) {
        int m = grid.length, n = grid[0].length;

        // A path from (0,0) to (m-1,n-1) always has exactly m+n-1 cells,
        // so it must be even in length to have equal '(' and ')'.
        if ((m + n) % 2 == 0) return false;
        // Trivial impossible cases: string can't start with ')' or end with '('.
        if (grid[0][0] == ')' || grid[m - 1][n - 1] == '(') return false;

        // Balance can never exceed the number of cells visited so far,
        // so m+n is a safe upper bound on any reachable balance.
        int maxBal = m + n;
        // Pack each cell's "set of reachable balances" into a bitset,
        // stored as an array of 64-bit words: bit b of the set means
        // "balance b is achievable here by some real, always-valid path".
        int words = (maxBal + 1 + 63) / 64;

        // dp[i][j] = bitset of reachable balances at cell (i,j)
        long[][][] dp = new long[m][n][words];
        setBit(dp[0][0], 1); // grid[0][0] is '(' (checked above), so balance starts at 1

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) continue;

                // Union of what's reachable from above and from the left —
                // this is just a bitwise OR, one instruction per 64 balances at once.
                long[] bits = new long[words];
                if (i > 0) {
                    for (int w = 0; w < words; w++) bits[w] |= dp[i - 1][j][w];
                }
                if (j > 0) {
                    for (int w = 0; w < words; w++) bits[w] |= dp[i][j - 1][w];
                }

                // Applying this cell's bracket shifts EVERY reachable balance
                // by ±1 in one pass — this is the whole point of the bitset trick:
                // no per-balance loop needed, the shift moves all bits together.
                if (grid[i][j] == '(') {
                    shiftLeftInPlace(bits, words);  // balance += 1 for every reachable value
                } else {
                    shiftRightInPlace(bits, words); // balance -= 1; any balance that would
                                                     // go negative (bit -1) just falls off
                                                     // the bottom and is correctly discarded
                }

                dp[i][j] = bits;
            }
        }

        // Valid path exists iff balance 0 is reachable at the destination.
        return getBit(dp[m - 1][n - 1], 0);
    }

    // Shifts every set bit up by one position (balance + 1), carrying
    // overflow bits from one 64-bit word into the next.
    private void shiftLeftInPlace(long[] bits, int words) {
        long carry = 0;
        for (int w = 0; w < words; w++) {
            long nextCarry = bits[w] >>> 63;      // top bit spills into next word
            bits[w] = (bits[w] << 1) | carry;     // shift this word, pull in carry from below
            carry = nextCarry;
        }
    }

    // Shifts every set bit down by one position (balance - 1). Processes
    // words from high to low since carry flows downward this time.
    private void shiftRightInPlace(long[] bits, int words) {
        long carry = 0;
        for (int w = words - 1; w >= 0; w--) {
            long nextCarry = bits[w] & 1;               // bottom bit spills into previous word
            bits[w] = (bits[w] >>> 1) | (carry << 63);  // shift this word, pull in carry from above
            carry = nextCarry;
        }
        // Note: the bit that falls off word 0's bottom represents balance -1
        // going negative — it's simply lost, which is exactly the correct
        // behavior (an invalid prefix is never revisited).
    }

    private void setBit(long[] bits, int i) {
        bits[i / 64] |= (1L << (i % 64));
    }

    private boolean getBit(long[] bits, int i) {
        return ((bits[i / 64] >>> (i % 64)) & 1L) != 0;
    }
}
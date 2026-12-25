class Solution {
    public int flipLights(int n, int presses) {
        int limit = (1 << Math.min(n, 6)) - 1;
        int[] buttons = {0b111111, 0b101010, 0b010101, 0b001001};
        boolean[] dp = new boolean[64];
        dp[0] = true;

        for (int p = 0; p < presses; p++) {
            boolean[] next = new boolean[64];
            for (int s = 0; s < 64; s++) {
                if (!dp[s]) continue;
                for (int b : buttons) next[(s ^ b) & limit] = true;
            }
            dp = next;
        }

        int count = 0;
        for (boolean reachable : dp) {
            if (reachable) count++;
        }
        return count;
    }
}
class Solution {
    public int numDistinct(String s, String t) {
        int n = s.length(), m = t.length();
        if (m > n) return 0;

        int[] dp = new int[m + 1];
        dp[0] = 1; // empty t matches once (empty subsequence)

        for (int i = 1; i <= n; i++) {
            char sc = s.charAt(i - 1);
            // iterate j backwards so dp[j-1] still holds previous row's value
            for (int j = Math.min(i, m); j >= 1; j--) {
                if (sc == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }

        return dp[m];
    }
}
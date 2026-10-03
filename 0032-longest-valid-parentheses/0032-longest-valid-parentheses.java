class Solution {
    public int longestValidParentheses(String s) {
        int n = s.length();
        if (n < 2) return 0;

        // dp[i] = length of the longest valid substring ending at index i
        int[] dp = new int[n];
        int maxLen = 0;

        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == ')') {
                if (s.charAt(i - 1) == '(') {
                    // Case "...()"
                    dp[i] = (i >= 2 ? dp[i - 2] : 0) + 2;
                } else if (i - dp[i - 1] - 1 >= 0 && s.charAt(i - dp[i - 1] - 1) == '(') {
                    // Case "...))" where the matching '(' sits before the inner valid block
                    int prev = i - dp[i - 1] - 2;
                    dp[i] = dp[i - 1] + 2 + (prev >= 0 ? dp[prev] : 0);
                }
                maxLen = Math.max(maxLen, dp[i]);
            }
        }
        return maxLen;
    }
}
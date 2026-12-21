class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length(), m = s2.length(), O = 1000;
        boolean[][][] dp = new boolean[n + 1][m + 1][2000];
        dp[0][0][O] = true;

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                for (int d = -999; d <= 999; d++) {
                    if (!dp[i][j][d + O]) continue;

                    if (d == 0) {
                        if (i < n && Character.isDigit(s1.charAt(i))) {
                            int num = 0;
                            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                                num = num * 10 + (s1.charAt(k) - '0');
                                dp[k + 1][j][num + O] = true;
                            }
                        }
                        if (j < m && Character.isDigit(s2.charAt(j))) {
                            int num = 0;
                            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                                num = num * 10 + (s2.charAt(k) - '0');
                                dp[i][k + 1][-num + O] = true;
                            }
                        }
                        if (i < n && j < m && Character.isLetter(s1.charAt(i))
                                && s1.charAt(i) == s2.charAt(j)) {
                            dp[i + 1][j + 1][O] = true;
                        }
                    } else if (d > 0) {
                        if (j < m) {
                            if (Character.isDigit(s2.charAt(j))) {
                                int num = 0;
                                for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                                    num = num * 10 + (s2.charAt(k) - '0');
                                    dp[i][k + 1][d - num + O] = true;
                                }
                            } else {
                                dp[i][j + 1][d - 1 + O] = true;
                            }
                        }
                    } else {
                        if (i < n) {
                            if (Character.isDigit(s1.charAt(i))) {
                                int num = 0;
                                for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                                    num = num * 10 + (s1.charAt(k) - '0');
                                    dp[k + 1][j][d + num + O] = true;
                                }
                            } else {
                                dp[i + 1][j][d + 1 + O] = true;
                            }
                        }
                    }
                }
            }
        }
        return dp[n][m][O];
    }
}
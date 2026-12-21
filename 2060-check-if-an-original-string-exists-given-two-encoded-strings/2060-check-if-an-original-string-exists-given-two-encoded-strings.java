import java.util.*;

class Solution {
    @SuppressWarnings("unchecked")
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        Set<Integer>[][] dp = new HashSet[n + 1][m + 1];
        for (int i = 0; i <= n; i++)
            for (int j = 0; j <= m; j++) dp[i][j] = new HashSet<>();
        dp[0][0].add(0);

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                for (int d : dp[i][j]) {
                    if (d == 0) {
                        if (i < n && Character.isDigit(s1.charAt(i))) {
                            int num = 0;
                            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                                num = num * 10 + (s1.charAt(k) - '0');
                                dp[k + 1][j].add(num);
                            }
                        }
                        if (j < m && Character.isDigit(s2.charAt(j))) {
                            int num = 0;
                            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                                num = num * 10 + (s2.charAt(k) - '0');
                                dp[i][k + 1].add(-num);
                            }
                        }
                        if (i < n && j < m && Character.isLetter(s1.charAt(i))
                                && s1.charAt(i) == s2.charAt(j)) {
                            dp[i + 1][j + 1].add(0);
                        }
                    } else if (d > 0) {
                        if (j < m) {
                            if (Character.isDigit(s2.charAt(j))) {
                                int num = 0;
                                for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                                    num = num * 10 + (s2.charAt(k) - '0');
                                    dp[i][k + 1].add(d - num);
                                }
                            } else dp[i][j + 1].add(d - 1);
                        }
                    } else {
                        if (i < n) {
                            if (Character.isDigit(s1.charAt(i))) {
                                int num = 0;
                                for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                                    num = num * 10 + (s1.charAt(k) - '0');
                                    dp[k + 1][j].add(d + num);
                                }
                            } else dp[i + 1][j].add(d + 1);
                        }
                    }
                }
            }
        }
        return dp[n][m].contains(0);
    }
}
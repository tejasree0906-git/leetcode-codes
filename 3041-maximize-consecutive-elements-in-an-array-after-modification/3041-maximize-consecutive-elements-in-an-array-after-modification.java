import java.util.*;

class Solution {
    public int maxSelectedElements(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int[] dp = new int[a[a.length - 1] + 3];
        int best = 1;
        for (int x : a) {
            dp[x + 1] = Math.max(dp[x + 1], dp[x] + 1);
            dp[x] = Math.max(dp[x], dp[x - 1] + 1);
            best = Math.max(best, Math.max(dp[x], dp[x + 1]));
        }
        return best;
    }
}
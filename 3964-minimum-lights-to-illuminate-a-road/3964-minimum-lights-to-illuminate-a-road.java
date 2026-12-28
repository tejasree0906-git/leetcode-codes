class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                diff[Math.max(0, i - lights[i])]++;
                diff[Math.min(n - 1, i + lights[i]) + 1]--;
            }
        }
        int[] dp = new int[n + 1];
        for (int i = 1, active = 0; i <= n; i++) {
            active += diff[i - 1];
            dp[i] = active > 0 ? dp[i - 1] : 1 + dp[Math.max(0, i - 3)];
        }
        return dp[n];
    }
}
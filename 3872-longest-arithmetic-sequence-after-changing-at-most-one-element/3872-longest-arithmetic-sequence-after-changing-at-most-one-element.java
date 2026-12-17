class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] L = new int[n]; // longest arithmetic run ending at i
        int[] R = new int[n]; // longest arithmetic run starting at i
        L[0] = 1;
        for (int i = 1; i < n; i++) {
            L[i] = 2;
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2])
                L[i] = L[i - 1] + 1;
        }
        R[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            R[i] = 2;
            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1])
                R[i] = R[i + 1] + 1;
        }

        int ans = 0;
        for (int x : L) ans = Math.max(ans, x);

        for (int i = 0; i < n; i++) {
            if (i >= 1) ans = Math.max(ans, L[i - 1] + 1);       // i is the end
            if (i <= n - 2) ans = Math.max(ans, R[i + 1] + 1);   // i is the start
            if (i >= 1 && i <= n - 2 && (nums[i + 1] - nums[i - 1]) % 2 == 0) {
                int h = (nums[i + 1] - nums[i - 1]) / 2;
                int left = (i >= 2 && nums[i - 1] - nums[i - 2] == h) ? L[i - 1] : 1;
                int right = (i + 2 < n && nums[i + 2] - nums[i + 1] == h) ? R[i + 1] : 1;
                ans = Math.max(ans, left + 1 + right);           // i is in the middle
            }
        }
        return ans;
    }
}

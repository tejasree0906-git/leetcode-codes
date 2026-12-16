class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] right = new int[n + 1];

        for (int i = n - 1; i >= 0; i--)
            right[i] = (i < n - 1 && nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;

        int ans = 1, left = 0; // left = run length ending at i-1
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.max(left, right[i + 1]) + (n > 1 ? 1 : 0));
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1])
                ans = Math.max(ans, left + 1 + right[i + 1]);
            left = (i > 0 && nums[i - 1] <= nums[i]) ? left + 1 : 1;
        }
        return ans;
    }
}
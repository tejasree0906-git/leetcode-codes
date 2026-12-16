class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length, prevStart = 0, start = 0, ans = 1;

        for (int end = 1; end <= n; end++) {
            if (end < n && nums[end] >= nums[end - 1]) continue;

            int len = end - start;
            ans = Math.max(ans, Math.min(n, len + 1));

            if (start > 0) {
                int prevLen = start - prevStart;
                boolean fixLast = prevLen > 1 && nums[start - 2] <= nums[start];
                boolean fixFirst = len > 1 && nums[start - 1] <= nums[start + 1];
                if (fixLast || fixFirst) ans = Math.max(ans, prevLen + len);
            }
            prevStart = start;
            start = end;
        }
        return ans;
    }
}
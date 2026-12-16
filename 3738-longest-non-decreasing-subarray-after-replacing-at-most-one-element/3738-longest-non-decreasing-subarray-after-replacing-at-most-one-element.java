class Solution {
    public int longestSubarray(int[] nums) {
        int keep = 1;   // no replacement used
        int now = 1;    // current element replaced
        int used = 1;   // an earlier element replaced
        long nowVal = Long.MIN_VALUE;
        int ans = 1;

        for (int i = 1; i < nums.length; i++) {
            int x = nums[i], prev = nums[i - 1];

            int newUsed = 2; // replace prev with a very small value
            if (x >= prev) newUsed = Math.max(newUsed, used + 1);
            if (x >= nowVal) newUsed = Math.max(newUsed, now + 1);

            now = keep + 1;
            nowVal = prev;
            keep = x >= prev ? keep + 1 : 1;
            used = newUsed;

            ans = Math.max(ans, Math.max(used, now));
        }
        return ans;
    }
}
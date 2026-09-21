class Solution {
    public long[] resultArray(int[] nums, int k) {
        // ---------------------------------------------------------
        // result[x] = total number of valid (prefix,suffix)-removal
        //             operations whose remaining product % k == x
        // ---------------------------------------------------------
        long[] result = new long[k];

        // -----------------------------------------------------------
        // cnt[x] = number of subarrays ENDING AT THE PREVIOUS INDEX
        //          whose product % k == x
        // -----------------------------------------------------------
        int[] cnt = new int[k];

        for (int num : nums) {
            // Reduce mod k FIRST to avoid int overflow later
            // (num can be up to 1e9, but r is now in [0, k-1])
            int r = num % k;

            // newCnt[x] = subarrays ENDING AT THE CURRENT INDEX
            //             whose product % k == x
            int[] newCnt = new int[k];

            // Case 1: the new subarray is just [num] itself
            newCnt[r]++;

            // Case 2: extend every subarray that ended at the
            // previous index by multiplying in the current element
            for (int x = 0; x < k; x++) {
                if (cnt[x] > 0) {
                    // x * r <= (k-1)^2 <= 16 for k <= 5 -> never overflows
                    newCnt[(x * r) % k] += cnt[x];
                }
            }

            // Slide the window forward
            cnt = newCnt;

            // Accumulate: every subarray ending here contributes
            // to the final answer for its remainder
            for (int x = 0; x < k; x++) {
                result[x] += cnt[x];
            }
        }

        return result;
    }
}
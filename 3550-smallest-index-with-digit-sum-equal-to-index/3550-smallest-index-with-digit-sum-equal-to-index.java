class Solution {
    /**
     * Finds the smallest index i such that digitSum(nums[i]) == i.
     * Time Complexity:  O(n * d) -> effectively O(n) since d (digits) <= 4
     * Space Complexity: O(1) — no extra data structures used
     */
    public int smallestIndex(int[] nums) {
        // Iterate left to right so the FIRST match found is the smallest index
        for (int i = 0; i < nums.length; i++) {

            int num = nums[i];   // current number to inspect
            int digitSum = 0;    // running sum of its digits

            // ---- Extract and sum digits one at a time ----
            do {
                digitSum += num % 10;  // add last digit
                num /= 10;              // strip last digit
            } while (num > 0);

            // ---- Check condition: digit sum matches current index ----
            if (digitSum == i) {
                return i;   // found smallest valid index — return immediately
            }
        }

        // No index satisfied the condition
        return -1;
    }
}
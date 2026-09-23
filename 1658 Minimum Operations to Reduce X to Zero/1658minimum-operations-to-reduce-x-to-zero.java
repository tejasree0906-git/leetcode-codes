class Solution {
    public int minOperations(int[] nums, int x) {
        int n = nums.length;
        
        // Step 1: Compute total sum of the array
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        
        // Step 2: We want to remove a prefix + suffix summing to x.
        // Equivalent to finding the LONGEST middle subarray whose sum = total - x.
        int target = total - x;
        
        // If target is negative, x is larger than the total sum -> impossible
        if (target < 0) {
            return -1;
        }
        
        // Edge case: target == 0 means the whole array must be removed
        // (no middle subarray needed, just remove everything)
        if (target == 0) {
            return n;
        }
        
        // Step 3: Sliding window to find the longest subarray with sum == target
        int left = 0;          // left pointer of the window
        int windowSum = 0;     // current sum of the window
        int maxLen = -1;       // length of the longest valid window found
        
        for (int right = 0; right < n; right++) {
            // Expand the window by including nums[right]
            windowSum += nums[right];
            
            // Shrink the window from the left while sum exceeds target
            while (windowSum > target && left <= right) {
                windowSum -= nums[left];
                left++;
            }
            
            // If current window sum matches target, record its length
            if (windowSum == target) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
        }
        
        // Step 4: If no valid window found, it's impossible to reach x
        if (maxLen == -1) {
            return -1;
        }
        
        // Step 5: Minimum removals = total elements - longest kept subarray
        return n - maxLen;
    }
}
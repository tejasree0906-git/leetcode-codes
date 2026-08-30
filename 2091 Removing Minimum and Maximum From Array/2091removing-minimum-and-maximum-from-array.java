class Solution {
    public int minimumDeletions(int[] nums) {
        int n = nums.length;
        int minIdx = 0, maxIdx = 0;
        for (int i = 1; i < n; i++) {
            if (nums[i] < nums[minIdx]) minIdx = i;
            if (nums[i] > nums[maxIdx]) maxIdx = i;
        }
        
        int i = Math.min(minIdx, maxIdx);
        int j = Math.max(minIdx, maxIdx);
        
        
        int fromFront = j + 1;
        // Option 2: remove both from back
        int fromBack = n - i;
        // Option 3: remove i from front, j from back
        int mixed = (i + 1) + (n - j);
        
        return Math.min(fromFront, Math.min(fromBack, mixed));
    }
}
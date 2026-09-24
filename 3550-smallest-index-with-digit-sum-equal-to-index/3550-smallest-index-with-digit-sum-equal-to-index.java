class Solution {
    public int smallestIndex(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int sum = String.valueOf(nums[i]).chars()
                    .map(c -> c - '0')
                    .sum();
            if (sum == i) return i;
        }
        return -1;
    }
}
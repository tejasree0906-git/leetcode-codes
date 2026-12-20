class Solution {
    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }

    private long sumMax(int[] nums) {
        long total = 0;
        for (int i = 0; i < nums.length; i++) {
            int max = nums[i];
            for (int j = i; j < nums.length; j++) {
                max = Math.max(max, nums[j]);
                total += max;
            }
        }
        return total;
    }

    private long sumMin(int[] nums) {
        long total = 0;
        for (int i = 0; i < nums.length; i++) {
            int min = nums[i];
            for (int j = i; j < nums.length; j++) {
                min = Math.min(min, nums[j]);
                total += min;
            }
        }
        return total;
    }
}
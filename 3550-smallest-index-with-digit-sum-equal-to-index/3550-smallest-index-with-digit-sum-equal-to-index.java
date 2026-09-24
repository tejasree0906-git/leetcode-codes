class Solution {
    public int smallestIndex(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (digitSum(nums[i]) == i) return i;
        }
        return -1;
    }
    
    private int digitSum(int n) {
        return n == 0 ? 0 : n % 10 + digitSum(n / 10);
    }
}
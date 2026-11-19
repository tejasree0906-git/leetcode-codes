import java.util.Arrays;

class Solution {
    public int minimizeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length, ans = Integer.MAX_VALUE;
        for (int left = 0; left <= 2; left++) {
            int right = 2 - left;
            ans = Math.min(ans, nums[n - 1 - right] - nums[left]);
        }
        return ans;
    }
}
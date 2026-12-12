import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {
        final long M = 100000;
        Arrays.sort(nums);
        int n = nums.length;
        long best = Math.max(
            Math.abs((long) nums[0] * nums[1]),
            Math.max(Math.abs((long) nums[n - 1] * nums[n - 2]),
                     Math.abs((long) nums[0] * nums[n - 1])));
        return best * M;
    }
}
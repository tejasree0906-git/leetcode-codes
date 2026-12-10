import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> finalVal = new HashMap<>();
        for (int i = operations.length - 1; i >= 0; i--) {
            int from = operations[i][0], to = operations[i][1];
            finalVal.put(from, finalVal.getOrDefault(to, to));
        }
        for (int i = 0; i < nums.length; i++) {
            nums[i] = finalVal.getOrDefault(nums[i], nums[i]);
        }
        return nums;
    }
}
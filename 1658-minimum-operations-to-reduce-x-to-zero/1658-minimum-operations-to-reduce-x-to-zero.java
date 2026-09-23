import java.util.HashMap;

class Solution {
    public int minOperations(int[] nums, int x) {
        int n = nums.length;
        int total = 0;
        for (int num : nums) total += num;
        
        int target = total - x;
        if (target < 0) return -1;
        if (target == 0) return n;   // <-- FIX: entire array must be removed
        
        HashMap<Integer, Integer> prefixIndex = new HashMap<>();
        prefixIndex.put(0, -1);
        
        int maxLen = -1;
        int prefixSum = 0;
        
        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            
            int need = prefixSum - target;
            if (prefixIndex.containsKey(need)) {
                int len = i - prefixIndex.get(need);
                maxLen = Math.max(maxLen, len);
            }
            
            prefixIndex.putIfAbsent(prefixSum, i);
        }
        
        return maxLen == -1 ? -1 : n - maxLen;
    }
}
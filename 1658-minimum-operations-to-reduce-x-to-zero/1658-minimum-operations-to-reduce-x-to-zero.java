import java.util.HashMap;

class Solution {
    public int minOperations(int[] nums, int x) {
        int n = nums.length;
        int[] prefix = new int[n + 1];
        int[] suffix = new int[n + 1];
        
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];
        for (int i = n - 1; i >= 0; i--) suffix[n - i] = suffix[n - i - 1] + nums[i];
        
        // Map suffix sum -> minimum suffix length needed to achieve that sum
        HashMap<Integer, Integer> suffixMap = new HashMap<>();
        for (int len = 0; len <= n; len++) {
            suffixMap.putIfAbsent(suffix[len], len);
        }
        
        int minOps = Integer.MAX_VALUE;
        
        // For each prefix length, check if a complementary suffix exists
        for (int pLen = 0; pLen <= n; pLen++) {
            int need = x - prefix[pLen];
            if (suffixMap.containsKey(need)) {
                int sLen = suffixMap.get(need);
                if (pLen + sLen <= n) {
                    minOps = Math.min(minOps, pLen + sLen);
                }
            }
        }
        
        return minOps == Integer.MAX_VALUE ? -1 : minOps;
    }
}
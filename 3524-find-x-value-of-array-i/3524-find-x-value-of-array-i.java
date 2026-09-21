class Solution {
    public long[] resultArray(int[] nums, int k) {
        long[] result = new long[k];
        int[] cnt = new int[k];
        
        for (int num : nums) {
            int r = num % k;                       // reduce first — max value k-1
            int[] newCnt = new int[k];
            newCnt[r]++;
            for (int x = 0; x < k; x++) {
                if (cnt[x] > 0) {
                    newCnt[(x * r) % k] += cnt[x];  // x*r < k*k <= 25, safe
                }
            }
            cnt = newCnt;
            for (int x = 0; x < k; x++) result[x] += cnt[x];
        }
        return result;
    }
}
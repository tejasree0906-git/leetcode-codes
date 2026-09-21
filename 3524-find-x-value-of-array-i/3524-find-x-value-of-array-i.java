class Solution {
    public long[] resultArray(int[] nums, int k) {
        int n = nums.length;
        long[] result = new long[k];
        int[] cnt = new int[k];
        
        for (int i = n - 1; i >= 0; i--) {
            int r = nums[i] % k;
            int[] newCnt = new int[k];
            newCnt[r]++;
            for (int x = 0; x < k; x++) {
                if (cnt[x] > 0) {
                    newCnt[(r * x) % k] += cnt[x];
                }
            }
            cnt = newCnt;
            for (int x = 0; x < k; x++) result[x] += cnt[x];
        }
        return result;
    }
}
class Solution {
    public long[] resultArray(int[] nums, int k) {
        int[][] mulTable = new int[k][k];
        for (int r = 0; r < k; r++)
            for (int x = 0; x < k; x++)
                mulTable[r][x] = (r * x) % k;
        
        long[] result = new long[k];
        int[] cnt = new int[k];
        
        for (int num : nums) {
            int r = num % k;
            int[] newCnt = new int[k];
            newCnt[r]++;
            int[] row = mulTable[r];
            for (int x = 0; x < k; x++) {
                if (cnt[x] > 0) {
                    newCnt[row[x]] += cnt[x];
                }
            }
            cnt = newCnt;
            for (int x = 0; x < k; x++) result[x] += cnt[x];
        }
        return result;
    }
}
class Solution {
    public long maxProduct(int[] nums) {
        final long M = 100000;
        int[] cnt = new int[100001];
        for (int x : nums) cnt[Math.abs(x)]++;

        long[] top = new long[2];
        int k = 0;
        for (int v = 100000; v >= 0 && k < 2; v--) {
            for (int c = cnt[v]; c > 0 && k < 2; c--) top[k++] = v;
        }
        return top[0] * top[1] * M;
    }
}
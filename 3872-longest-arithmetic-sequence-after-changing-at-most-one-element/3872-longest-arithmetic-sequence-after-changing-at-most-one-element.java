class Solution {
    private int[] nums;
    private int n;
    private int cacheEnd = -1, cacheD = 0; // end index and diff of the latest scanned run

    // longest arithmetic run starting at p (amortised O(1))
    private int R(int p) {
        if (p >= n - 1) return 1;
        int d = nums[p + 1] - nums[p];
        if (cacheD != d || cacheEnd < p + 1) {
            int q = p + 1;
            while (q + 1 < n && nums[q + 1] - nums[q] == d) q++;
            cacheEnd = q;
            cacheD = d;
        }
        return cacheEnd - p + 1;
    }

    public int longestArithmetic(int[] nums) {
        this.nums = nums;
        this.n = nums.length;
        cacheEnd = -1;

        int ans = 2;
        int Lprev = 0; // longest run ending at i-1
        for (int i = 0; i < n; i++) {
            if (i >= 1) ans = Math.max(ans, Lprev + 1);
            if (i <= n - 2) {
                int r = R(i + 1);
                ans = Math.max(ans, r + 1);
                if (i >= 1 && (nums[i + 1] - nums[i - 1]) % 2 == 0) {
                    int h = (nums[i + 1] - nums[i - 1]) / 2;
                    int left = (i >= 2 && nums[i - 1] - nums[i - 2] == h) ? Lprev : 1;
                    int right = (i + 2 < n && nums[i + 2] - nums[i + 1] == h) ? r : 1;
                    ans = Math.max(ans, left + 1 + right);
                }
            }
            // update L for index i
            if (i == 0) Lprev = 1;
            else if (i == 1) Lprev = 2;
            else Lprev = (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) ? Lprev + 1 : 2;
            ans = Math.max(ans, Lprev);
        }
        return ans;
    }
}
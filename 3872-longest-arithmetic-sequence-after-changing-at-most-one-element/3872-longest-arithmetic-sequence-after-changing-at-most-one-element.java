class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length, m = n - 1;
        int[] e = new int[m];
        for (int j = 0; j < m; j++) e[j] = nums[j + 1] - nums[j];

        int[] endr = new int[m]; // run of equal diffs ending at j
        int[] sta = new int[m];  // run of equal diffs starting at j
        java.util.Arrays.fill(endr, 1);
        java.util.Arrays.fill(sta, 1);
        for (int j = 1; j < m; j++)
            if (e[j] == e[j - 1]) endr[j] = endr[j - 1] + 1;
        for (int j = m - 2; j >= 0; j--)
            if (e[j] == e[j + 1]) sta[j] = sta[j + 1] + 1;

        int k = 0; // best count of diffs
        for (int x : endr) k = Math.max(k, x);

        for (int i = 0; i < n; i++) {
            // replacing nums[i] keeps e[i-1] + e[i] fixed, so both diffs become s/2
            if (i >= 1 && i <= n - 2) {
                int s = e[i - 1] + e[i];
                if (s % 2 == 0) {
                    int h = s / 2;
                    int a = (i >= 2 && e[i - 2] == h) ? endr[i - 2] : 0;
                    int b = (i + 1 <= m - 1 && e[i + 1] == h) ? sta[i + 1] : 0;
                    k = Math.max(k, a + b + 2);
                }
            }
            if (i >= 2) k = Math.max(k, endr[i - 2] + 1);      // i ends the subarray
            if (i + 1 <= m - 1) k = Math.max(k, sta[i + 1] + 1); // i starts the subarray
        }
        return k + 1; // k diffs means k + 1 elements
    }
}

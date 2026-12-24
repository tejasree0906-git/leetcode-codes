import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        long n = s.length();
        long total = 26 * n * (n + 1) / 2;
        int[] prev = new int[26];
        Arrays.fill(prev, -1);
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            long gap = i - prev[c] - 1;
            total -= gap * (gap + 1) / 2;
            prev[c] = i;
        }
        for (int p : prev) {
            long gap = n - p - 1;
            total -= gap * (gap + 1) / 2;
        }
        return total;
    }
}
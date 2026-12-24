import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] prev = new int[26];
        Arrays.fill(prev, -1);
        long total = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            total += (long) (i - prev[c]) * (n - i);
            prev[c] = i;
        }
        return total;
    }
}
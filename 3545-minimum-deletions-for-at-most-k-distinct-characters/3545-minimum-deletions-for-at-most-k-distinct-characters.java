class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int longest = 0;

        for (int mask = 0; mask < (1 << n); mask++) {
            int seen = 0; // letters present in the kept characters
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    seen |= 1 << (s.charAt(i) - 'a');
                }
            }
            if (Integer.bitCount(seen) <= k) {
                longest = Math.max(longest, Integer.bitCount(mask));
            }
        }
        return n - longest;
    }
}
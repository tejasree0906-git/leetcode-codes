class Solution {
    public int distinctSubseqII(String s) {
        int MOD = 1_000_000_007;
        long[] end = new long[26];
        long total = 0;

        for (int k = 0; k < s.length(); k++) {
            int idx = s.charAt(k) - 'a';
            long newEnd = (total + 1) % MOD;
            total = (total - end[idx] + newEnd + MOD) % MOD;
            end[idx] = newEnd;
        }

        return (int) (total % MOD);
    }
}
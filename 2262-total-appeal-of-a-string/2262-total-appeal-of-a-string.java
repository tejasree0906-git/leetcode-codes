class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];   // 1-based index, 0 = not seen
        long cur = 0, total = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            cur += i + 1 - last[c];
            last[c] = i + 1;
            total += cur;
        }
        return total;
    }
}
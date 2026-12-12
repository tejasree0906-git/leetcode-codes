class Solution {
    public long maxProduct(int[] nums) {
        final long M = 100000;
        long m1 = 0, m2 = 0;            // two largest absolute values
        for (int x : nums) {
            long a = Math.abs((long) x);
            if (a > m1) { m2 = m1; m1 = a; }
            else if (a > m2) m2 = a;
        }
        return m1 * m2 * M;
    }
}
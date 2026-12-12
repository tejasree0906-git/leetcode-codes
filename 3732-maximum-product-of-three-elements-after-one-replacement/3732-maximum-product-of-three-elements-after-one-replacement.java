class Solution {
    public long maxProduct(int[] nums) {
        final long M = 100000;
        long max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;
        long min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;

        for (int x : nums) {
            if (x > max1) { max2 = max1; max1 = x; }
            else if (x > max2) max2 = x;

            if (x < min1) { min2 = min1; min1 = x; }
            else if (x < min2) min2 = x;
        }
        long best = Math.max(Math.abs(max1 * max2),
                    Math.max(Math.abs(min1 * min2), Math.abs(max1 * min1)));
        return best * M;
    }
}
class Solution {
    public int minimizeSum(int[] nums) {
        int[] lo = new int[3];
        int[] hi = new int[3];
        java.util.Arrays.fill(lo, Integer.MAX_VALUE);
        java.util.Arrays.fill(hi, Integer.MIN_VALUE);

        for (int x : nums) {
            // insert into lo (ascending, 3 smallest)
            if (x < lo[2]) {
                lo[2] = x;
                if (lo[2] < lo[1]) { int t = lo[1]; lo[1] = lo[2]; lo[2] = t; }
                if (lo[1] < lo[0]) { int t = lo[0]; lo[0] = lo[1]; lo[1] = t; }
            }
            // insert into hi (descending, 3 largest)
            if (x > hi[2]) {
                hi[2] = x;
                if (hi[2] > hi[1]) { int t = hi[1]; hi[1] = hi[2]; hi[2] = t; }
                if (hi[1] > hi[0]) { int t = hi[0]; hi[0] = hi[1]; hi[1] = t; }
            }
        }
        return Math.min(hi[0] - lo[2],
               Math.min(hi[1] - lo[1], hi[2] - lo[0]));
    }
}
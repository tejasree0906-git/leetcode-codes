class Solution {
    public int bulbSwitch(int n) {
        long lo = 0, hi = n;
        while (lo < hi) {
            long mid = (lo + hi + 1) / 2;
            if (mid * mid <= n) lo = mid;
            else hi = mid - 1;
        }
        return (int) lo;
    }
}
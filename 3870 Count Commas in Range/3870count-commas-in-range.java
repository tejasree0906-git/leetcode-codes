class Solution {
    public int countCommas(int n) {
        long total = 0;
        long lower = 1;
        long upper = 9;
        int len = 1;

        while (lower <= n) {
            int commasPerNumber = (len - 1) / 3;
            if (commasPerNumber > 0) {
                long rangeEnd = Math.min(upper, n);
                long count = rangeEnd - lower + 1;
                total += count * commasPerNumber;
            }
            lower = upper + 1;
            upper = upper * 10 + 9;
            len++;
        }

        return (int) total;
    }
}
class Solution {
    public int minimumBuckets(String hamsters) {
        char[] a = hamsters.toCharArray();
        int n = a.length, count = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (a[i] != 'H') continue;
            if (i + 1 < n && a[i + 1] == 'B') continue;   // already fed from right
            if (i > 0 && a[i - 1] == '.') {               // prefer left bucket
                a[i - 1] = 'B';
                count++;
            } else if (i + 1 < n && a[i + 1] == '.') {    // fallback: right bucket
                a[i + 1] = 'B';
                count++;
            } else {
                return -1;
            }
        }
        return count;
    }
}
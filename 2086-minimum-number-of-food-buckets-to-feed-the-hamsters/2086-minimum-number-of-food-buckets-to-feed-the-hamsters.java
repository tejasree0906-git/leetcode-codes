class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length(), count = 0, i = 0;
        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    count++;
                    i += 3;                               // bucket at i+1 feeds i and i+2
                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    count++;
                    i++;
                } else {
                    return -1;
                }
            } else {
                i++;
            }
        }
        return count;
    }
}
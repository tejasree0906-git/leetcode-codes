public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1, high = 1;
        while (!isBadVersion(high)) {
            low = high + 1;
            high = (high > n / 2) ? n : high * 2;
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (isBadVersion(mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}
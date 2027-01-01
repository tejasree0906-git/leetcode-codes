public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        return search(1, n);
    }

    private int search(int low, int high) {
        if (low == high) {
            return low;
        }
        int mid = low + (high - low) / 2;
        if (isBadVersion(mid)) {
            return search(low, mid);
        }
        return search(mid + 1, high);
    }
}
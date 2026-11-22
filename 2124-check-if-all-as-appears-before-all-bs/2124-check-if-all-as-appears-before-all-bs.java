// 5. Compare with sorted string — O(n log n)
// A valid string is already in sorted order ("a" < "b").
import java.util.Arrays;

class Solution {
    public boolean checkString(String s) {
        char[] arr = s.toCharArray();
        char[] sorted = arr.clone();
        Arrays.sort(sorted);
        return Arrays.equals(arr, sorted);
    }
}
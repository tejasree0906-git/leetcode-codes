// 1. Contains "ba" check — O(n)
// If any 'b' is immediately followed by 'a', order is broken (and vice versa, any violation implies a "ba" substring).
class Solution {
    public boolean checkString(String s) {
        return !s.contains("ba");
    }
}
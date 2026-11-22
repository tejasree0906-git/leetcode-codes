// 2. Single pass with a flag — O(n), O(1) space
class Solution {
    public boolean checkString(String s) {
        boolean seenB = false;
        for (char c : s.toCharArray()) {
            if (c == 'b') seenB = true;
            else if (seenB) return false; // 'a' after a 'b'
        }
        return true;
    }
}
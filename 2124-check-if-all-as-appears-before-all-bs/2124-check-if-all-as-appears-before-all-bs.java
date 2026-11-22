// 4. Index comparison: last 'a' must come before first 'b' — O(n)
class Solution {
    public boolean checkString(String s) {
        int lastA = s.lastIndexOf('a');
        int firstB = s.indexOf('b');
        return lastA == -1 || firstB == -1 || lastA < firstB;
    }
}
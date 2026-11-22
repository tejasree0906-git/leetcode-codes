// 3. Adjacent-pair comparison — O(n)
// Order is valid iff no position has s[i] > s[i+1] ('b' > 'a').
class Solution {
    public boolean checkString(String s) {
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) > s.charAt(i + 1)) return false;
        }
        return true;
    }
}
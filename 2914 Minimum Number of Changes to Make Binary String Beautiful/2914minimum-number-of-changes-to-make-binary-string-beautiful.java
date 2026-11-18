class Solution {
    public int minChanges(String s) {
        int left = 0, right = 1, count = 0;
        while (right < s.length()) {
            if (s.charAt(left) != s.charAt(right)) count++;
            left += 2;
            right += 2;
        }
        return count;
    }
}
class Solution {
    public int firstMatchingIndex(String s) {
        String r = new StringBuilder(s).reverse().toString();
        for (int i = 0; i < s.length(); i++)
            if (s.charAt(i) == r.charAt(i)) return i;
        return -1;
    }
}
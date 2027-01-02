class Solution {
    public int secondHighest(String s) {
        int mask = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) mask |= 1 << (c - '0');
        }
        mask ^= Integer.highestOneBit(mask);
        return mask == 0 ? -1 : 31 - Integer.numberOfLeadingZeros(mask);
    }
}
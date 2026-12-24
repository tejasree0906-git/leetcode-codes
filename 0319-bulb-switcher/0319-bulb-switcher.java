class Solution {
    public int bulbSwitch(int n) {
        int count = 0;
        for (int odd = 1; n >= odd; odd += 2) {
            n -= odd;
            count++;
        }
        return count;
    }
}
class Solution {
    public int bulbSwitch(int n) {
        int result = 0;
        int bit = 1 << 30;
        while (bit > n) bit >>= 2;
        while (bit != 0) {
            if (n >= result + bit) {
                n -= result + bit;
                result = (result >> 1) + bit;
            } else {
                result >>= 1;
            }
            bit >>= 2;
        }
        return result;
    }
}
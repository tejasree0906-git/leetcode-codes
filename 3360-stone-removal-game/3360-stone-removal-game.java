class Solution {
    public boolean canAliceWin(int n) {
        // n: 1-9 -> F, 10-18 -> T, 19-26 -> F, 27-33 -> T, 34-39 -> F, 40-44 -> T, 45-48 -> F, 49-50 -> T
        if (n < 10) return false;
        if (n < 19) return true;
        if (n < 27) return false;
        if (n < 34) return true;
        if (n < 40) return false;
        if (n < 45) return true;
        if (n < 49) return false;
        return true;
    }
}
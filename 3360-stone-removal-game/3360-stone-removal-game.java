class Solution {
    public boolean canAliceWin(int n) {
        return play(n, 10, true);
    }
    private boolean play(int n, int take, boolean aliceTurn) {
        if (take == 0 || n < take) return !aliceTurn; // current player loses
        return play(n - take, take - 1, !aliceTurn);
    }
}
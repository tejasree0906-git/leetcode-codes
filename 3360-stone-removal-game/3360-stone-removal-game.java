class Solution {
    public boolean canAliceWin(int n) {
        int take = 10, moves = 0;
        while (n >= take && take > 0) {
            n -= take--;
            moves++;
        }
        return moves % 2 == 1; // odd number of moves made, so Bob is stuck
    }
}
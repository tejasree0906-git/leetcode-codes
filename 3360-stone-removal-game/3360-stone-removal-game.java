class Solution {
    public boolean canAliceWin(int n) {
        // Cumulative stones needed: 10, 19, 27, 34, 40, 45, 49, 52, 54, 55
        // Alice wins if the number of completed moves is odd.
        int[] cum = {10, 19, 27, 34, 40, 45, 49, 52, 54, 55};
        int moves = 0;
        for (int c : cum) {
            if (n >= c) moves++;
            else break;
        }
        return moves % 2 == 1;
    }
}
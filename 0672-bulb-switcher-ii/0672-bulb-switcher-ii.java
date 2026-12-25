class Solution {
    public int flipLights(int n, int presses) {
        int[][] table = {
            {1, 2, 2, 2},   // n = 1
            {1, 3, 4, 4},   // n = 2
            {1, 4, 7, 8}    // n >= 3
        };
        return table[Math.min(n, 3) - 1][Math.min(presses, 3)];
    }
}
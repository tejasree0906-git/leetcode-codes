class Solution {
    public boolean canAliceWin(int n) {
        int take = 10;
        boolean alice = true;
        while (n >= take && take > 0) {
            n -= take;
            take--;
            alice = !alice;
        }
        return !alice; // the player who just failed to move is the loser
    }
}
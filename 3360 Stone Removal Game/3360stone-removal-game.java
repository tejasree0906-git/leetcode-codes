import java.util.stream.IntStream;

class Solution {
    public boolean canAliceWin(int n) {
        int moves = (int) IntStream.rangeClosed(1, 10)
            .map(i -> 10 - i + 1)        // take values: 10, 9, ..., 1
            .boxed()
            .reduce(new int[]{n, 0}, (st, t) -> {
                if (st[0] >= t && st[1] == (10 - t)) { st[0] -= t; st[1]++; }
                return st;
            }, (a, b) -> a)[1];
        return moves % 2 == 1;
    }
}
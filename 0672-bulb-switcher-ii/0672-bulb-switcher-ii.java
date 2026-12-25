import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        int limit = (1 << Math.min(n, 6)) - 1;
        int[] buttons = {0b111111, 0b101010, 0b010101, 0b001001};
        Set<Integer> states = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int used = Integer.bitCount(mask);
            if (used > presses || (presses - used) % 2 != 0) continue;

            int state = 0;
            for (int i = 0; i < 4; i++) {
                if ((mask & (1 << i)) != 0) state ^= buttons[i];
            }
            states.add(state & limit);
        }
        return states.size();
    }
}
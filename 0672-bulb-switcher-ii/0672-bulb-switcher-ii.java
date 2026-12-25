import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        int limit = (1 << Math.min(n, 6)) - 1;
        int[] buttons = {0b111111, 0b101010, 0b010101, 0b001001};
        Set<Integer> current = new HashSet<>();
        current.add(0);

        // The number of states stops changing after 3 presses
        for (int p = 0; p < Math.min(presses, 3); p++) {
            Set<Integer> next = new HashSet<>();
            for (int state : current) {
                for (int b : buttons) next.add((state ^ b) & limit);
            }
            current = next;
        }
        return current.size();
    }
}
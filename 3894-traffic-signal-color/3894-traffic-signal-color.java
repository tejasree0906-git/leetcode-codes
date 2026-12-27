class Solution {
    private enum Signal {
        Green(0, 0), Orange(30, 30), Red(31, 90);

        private final int low, high;

        Signal(int low, int high) {
            this.low = low;
            this.high = high;
        }
    }

    public String trafficSignal(int timer) {
        for (Signal s : Signal.values()) {
            if (timer >= s.low && timer <= s.high) return s.name();
        }
        return "Invalid";
    }
}
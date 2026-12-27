import java.util.Arrays;

class Solution {
    public String trafficSignal(int timer) {
        String[] signal = new String[1001];
        Arrays.fill(signal, "Invalid");
        Arrays.fill(signal, 31, 91, "Red");   // end index is exclusive
        signal[0] = "Green";
        signal[30] = "Orange";
        return signal[timer];
    }
}


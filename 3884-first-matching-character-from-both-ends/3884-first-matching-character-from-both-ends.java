import java.util.stream.*;

class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        return IntStream.range(0, n)
                .filter(i -> s.charAt(i) == s.charAt(n - i - 1))
                .findFirst()
                .orElse(-1);
    }
}
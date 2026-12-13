import java.util.stream.*;

class Solution {
    public String replaceDigits(String s) {
        return IntStream.range(0, s.length())
                .mapToObj(i -> i % 2 == 0
                        ? String.valueOf(s.charAt(i))
                        : String.valueOf((char) (s.charAt(i - 1) + (s.charAt(i) - '0'))))
                .collect(Collectors.joining());
    }
}
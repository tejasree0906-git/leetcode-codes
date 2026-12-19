import java.util.stream.IntStream;

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        return IntStream.rangeClosed(1, words.length)
                .anyMatch(k -> String.join("", java.util.Arrays.copyOf(words, k)).equals(s));
    }
}
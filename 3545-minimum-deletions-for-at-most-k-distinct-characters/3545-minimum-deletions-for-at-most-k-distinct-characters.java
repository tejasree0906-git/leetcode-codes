import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

class Solution {
    public int minDeletion(String s, int k) {
        Map<Integer, Long> map = s.chars()
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return map.values().stream()
                .sorted()
                .limit(Math.max(0, map.size() - k))
                .mapToInt(Long::intValue)
                .sum();
    }
}
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        List<Integer> counts = new ArrayList<>(map.values());
        Collections.sort(counts);

        int deletions = 0;
        for (int i = 0; i < counts.size() - k; i++) {
            deletions += counts.get(i);
        }
        return deletions;
    }
}
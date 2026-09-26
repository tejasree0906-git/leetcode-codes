import java.util.*;

class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        // Build a lookup table: key -> value, for O(1) access during the scan
        Map<String, String> keyToValue = new HashMap<>();
        for (List<String> pair : knowledge) {
            keyToValue.put(pair.get(0), pair.get(1));
        }

        StringBuilder result = new StringBuilder();
        int n = s.length();
        int i = 0;

        // Single pass through the string — O(n + m) overall
        while (i < n) {
            char current = s.charAt(i);

            if (current == '(') {
                // Found the start of a bracket pair — find its matching ')'
                int closeIndex = s.indexOf(')', i);

                // Extract the key between the parentheses
                String key = s.substring(i + 1, closeIndex);

                // Look up the value; fall back to "?" if unknown
                result.append(keyToValue.getOrDefault(key, "?"));

                // Jump past the closing bracket
                i = closeIndex + 1;
            } else {
                // Regular character outside any brackets — copy as-is
                result.append(current);
                i++;
            }
        }

        return result.toString();
    }
}
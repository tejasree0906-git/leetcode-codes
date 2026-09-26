import java.util.*;

class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        Map<String, String> map = new HashMap<>();
        for (List<String> pair : knowledge) {
            map.put(pair.get(0), pair.get(1));
        }

        // Split into segments, keeping track of open/close markers
        String[] tokens = s.split("(?=\\()|(?<=\\))");
        StringBuilder res = new StringBuilder();

        for (String token : tokens) {
            if (token.startsWith("(") && token.endsWith(")")) {
                String key = token.substring(1, token.length() - 1);
                res.append(map.getOrDefault(key, "?"));
            } else {
                res.append(token);
            }
        }
        return res.toString();
    }
}
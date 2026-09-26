import java.util.*;
import java.util.regex.*;

class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        Map<String, String> map = new HashMap<>();
        for (List<String> pair : knowledge) {
            map.put(pair.get(0), pair.get(1));
        }

        Pattern pattern = Pattern.compile("\\(([a-z]+)\\)");
        Matcher matcher = pattern.matcher(s);
        StringBuilder res = new StringBuilder();

        while (matcher.find()) {
            String value = map.getOrDefault(matcher.group(1), "?");
            matcher.appendReplacement(res, Matcher.quoteReplacement(value));
        }
        matcher.appendTail(res);

        return res.toString();
    }
}
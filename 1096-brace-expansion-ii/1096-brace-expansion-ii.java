import java.util.*;

class Solution {
    public List<String> braceExpansionII(String expression) {
        int[] pos = {0};
        TreeSet<String> result = parseExpr(expression, pos);
        return new ArrayList<>(result);
    }

    private TreeSet<String> parseExpr(String s, int[] pos) {
        TreeSet<String> result = parseTerm(s, pos);
        while (pos[0] < s.length() && s.charAt(pos[0]) == ',') {
            pos[0]++;
            result.addAll(parseTerm(s, pos));
        }
        return result;
    }

    private TreeSet<String> parseTerm(String s, int[] pos) {
        TreeSet<String> result = new TreeSet<>();
        result.add("");
        while (pos[0] < s.length() && s.charAt(pos[0]) != ',' && s.charAt(pos[0]) != '}') {
            TreeSet<String> factor = parseFactor(s, pos);
            TreeSet<String> merged = new TreeSet<>();
            for (String a : result) {
                for (String b : factor) {
                    merged.add(a + b);
                }
            }
            result = merged;
        }
        return result;
    }

    private TreeSet<String> parseFactor(String s, int[] pos) {
        TreeSet<String> result = new TreeSet<>();
        if (s.charAt(pos[0]) == '{') {
            pos[0]++;
            result = parseExpr(s, pos);
            pos[0]++; // skip '}'
        } else {
            int start = pos[0];
            while (pos[0] < s.length() && Character.isLowerCase(s.charAt(pos[0]))) {
                pos[0]++;
            }
            result.add(s.substring(start, pos[0]));
        }
        return result;
    }
}
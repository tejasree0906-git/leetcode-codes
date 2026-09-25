import java.util.*;

class Solution {
    private String s;
    private int i;

    public List<String> braceExpansionII(String expression) {
        this.s = expression;
        this.i = 0;
        TreeSet<String> result = parseExpr();
        return new ArrayList<>(result);
    }

    private TreeSet<String> parseExpr() {
        TreeSet<String> result = parseTerm();
        while (i < s.length() && s.charAt(i) == ',') {
            i++;
            result.addAll(parseTerm());
        }
        return result;
    }

    private TreeSet<String> parseTerm() {
        TreeSet<String> result = new TreeSet<>();
        result.add("");
        while (i < s.length() && s.charAt(i) != ',' && s.charAt(i) != '}') {
            TreeSet<String> factor = parseFactor();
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

    private TreeSet<String> parseFactor() {
        TreeSet<String> result = new TreeSet<>();
        if (s.charAt(i) == '{') {
            i++;              // skip '{'
            result = parseExpr();
            i++;              // skip '}'
        } else {
            int start = i;
            while (i < s.length() && Character.isLowerCase(s.charAt(i))) {
                i++;
            }
            result.add(s.substring(start, i));
        }
        return result;
    }
}
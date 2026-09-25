import java.util.*;

class Solution {
    // Single pointer into the expression, shared across all recursive calls
    private int pos = 0;
    private String expr;

    public List<String> braceExpansionII(String expression) {
        this.expr = expression;
        this.pos = 0;

        // Parse the whole expression into the final set of words
        Set<String> resultSet = parseUnion();

        // Sort once at the end (HashSet during computation is faster than TreeSet)
        List<String> result = new ArrayList<>(resultSet);
        Collections.sort(result);
        return result;
    }

    // ----------------------------------------------------------------------
    // parseUnion handles comma-separated terms:  term , term , term ...
    // Result = union of all term results
    // ----------------------------------------------------------------------
    private Set<String> parseUnion() {
        Set<String> result = new HashSet<>(parseConcat());

        while (pos < expr.length() && expr.charAt(pos) == ',') {
            pos++;                          // skip ','
            result.addAll(parseConcat());   // union with next term
        }

        return result;
    }

    // ----------------------------------------------------------------------
    // parseConcat handles concatenation of factors: factor factor factor ...
    // Result = cartesian product concatenation of all factor results
    // Stops when it sees ',' (next term) or '}' (end of enclosing group)
    // ----------------------------------------------------------------------
    private Set<String> parseConcat() {
        Set<String> result = new HashSet<>();
        result.add("");   // identity element for concatenation

        while (pos < expr.length() && expr.charAt(pos) != ',' && expr.charAt(pos) != '}') {
            Set<String> factor = parseFactor();
            Set<String> merged = new HashSet<>();

            // Cartesian product: combine every existing prefix with every new suffix
            for (String prefix : result) {
                for (String suffix : factor) {
                    merged.add(prefix + suffix);
                }
            }
            result = merged;
        }

        return result;
    }

    // ----------------------------------------------------------------------
    // parseFactor handles a single unit:
    //   - a brace-enclosed sub-expression  { ... }
    //   - a run of consecutive lowercase letters (a plain word)
    // ----------------------------------------------------------------------
    private Set<String> parseFactor() {
        if (expr.charAt(pos) == '{') {
            pos++;                       // skip '{'
            Set<String> inner = parseUnion();
            pos++;                       // skip '}'
            return inner;
        }

        // Plain letters: consume the whole run as one word
        int start = pos;
        while (pos < expr.length() && Character.isLowerCase(expr.charAt(pos))) {
            pos++;
        }

        Set<String> singleWord = new HashSet<>();
        singleWord.add(expr.substring(start, pos));
        return singleWord;
    }
}
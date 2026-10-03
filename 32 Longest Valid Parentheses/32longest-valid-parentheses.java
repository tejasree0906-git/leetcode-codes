/**
 * LeetCode 32: Longest Valid Parentheses
 *
 * Approach : Two-pass counting (no stack, no extra array)
 * Time     : O(n)
 * Space    : O(1)
 *
 * Idea:
 *   A valid substring has equal '(' and ')' counts, and no prefix
 *   contains more ')' than '('. Scanning in one direction can miss
 *   valid runs that are blocked by excess ')' on the left, so we scan
 *   twice:
 *     - Left -> Right : catches valid runs when ')' never outnumbers '('
 *     - Right -> Left : catches valid runs when '(' never outnumbers ')'
 */
class Solution {

    public int longestValidParentheses(String s) {
        int maxLen = 0;

        // ── Pass 1 : Left → Right ───────────────────────────────────────
        // Reset both counters whenever ')' outnumbers '(' (no valid
        // substring can extend past that point).
        int open = 0, close = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }

            if (open == close) {
                maxLen = Math.max(maxLen, 2 * close);   // balanced block found
            } else if (close > open) {
                open = close = 0;                       // unmatched ')' → restart
            }
        }

        // ── Pass 2 : Right → Left ───────────────────────────────────────
        // Mirror of pass 1. Reset when '(' outnumbers ')' so that
        // unmatched leading '(' characters are skipped correctly.
        open = close = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }

            if (open == close) {
                maxLen = Math.max(maxLen, 2 * open);    // balanced block found
            } else if (open > close) {
                open = close = 0;                       // unmatched '(' → restart
            }
        }

        // ── Result ──────────────────────────────────────────────────────
        return maxLen;
    }
}
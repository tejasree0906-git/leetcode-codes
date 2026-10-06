/**
 * LeetCode 921 - Minimum Add to Make Parentheses Valid
 *
 * Approach: single-pass balance tracking.
 *
 * Walk the string once while tracking the running balance of open
 * parentheses. A ')' that drives the balance below zero has no matching '(',
 * so one '(' must be inserted before it; we count that move and reset the
 * balance to zero. Whatever balance remains at the end is unmatched '(',
 * each needing one ')' appended.
 *
 * Time:  O(n) - one pass over the string
 * Space: O(1) - only two integer counters
 */
class Solution {

    public int minAddToMakeValid(String s) {
        // Number of unmatched '(' seen so far (net open count).
        int balance = 0;

        // Number of insertions required to fix unmatched ')' characters.
        int moves = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                // An opening parenthesis waits for a closing partner.
                balance++;
            } else {
                // A closing parenthesis consumes a pending '(' if one exists.
                balance--;

                // Balance below zero means this ')' had nothing to match,
                // so we insert a '(' before it and start the count fresh.
                if (balance < 0) {
                    moves++;
                    balance = 0;
                }
            }
        }

        // Every '(' still pending at the end needs a ')' appended.
        return moves + balance;
    }
}
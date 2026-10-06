// Version 3: Balance tracking (single integer)
class Solution {
    public int minAddToMakeValid(String s) {
        int balance = 0;   // net count of '(' minus ')'
        int moves = 0;

        for (int i = 0; i < s.length(); i++) {
            balance += (s.charAt(i) == '(') ? 1 : -1;
            if (balance < 0) {       // a ')' went unmatched
                moves++;             // insert a '(' to fix it
                balance = 0;
            }
        }
        return moves + balance;      // remaining '(' need ')'
    }
}
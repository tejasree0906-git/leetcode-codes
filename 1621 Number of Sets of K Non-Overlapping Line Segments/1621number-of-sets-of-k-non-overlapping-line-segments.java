class Solution {
    private static final int MOD = 1_000_000_007;
    
    public int numberOfSets(int n, int k) {
        // Key insight: choosing k non-overlapping segments (endpoints allowed to be shared,
        // integer coordinates 0..n-1) is equivalent to choosing 2k values from an extended
        // range of (n + k - 1) slots. This is a classic "stars and bars" transformation:
        // sorting 2k endpoints with allowed ties, after shifting for the ties,
        // becomes choosing 2k distinct values out of (n - 1 + k) options.
        // So the answer collapses to a single binomial coefficient:
        //
        //      answer = C(n + k - 1, 2k) mod (1e9 + 7)
        
        int top = n + k - 1;   // "n" in C(top, bottom)
        int bottom = 2 * k;    // "r" in C(top, bottom)
        
        return (int) binomialMod(top, bottom);
    }
    
    // Computes C(top, bottom) % MOD using precomputed factorials + modular inverses
    private long binomialMod(int top, int bottom) {
        // fact[i]    = i! mod MOD
        // invFact[i] = (i!)^(-1) mod MOD  (modular multiplicative inverse of i!)
        long[] fact = new long[top + 1];
        long[] invFact = new long[top + 1];
        
        // Step 1: build factorial table iteratively — O(top)
        fact[0] = 1;
        for (int i = 1; i <= top; i++) {
            fact[i] = (fact[i - 1] * i) % MOD;
        }
        
        // Step 2: compute invFact[top] directly via Fermat's Little Theorem
        // (valid since MOD is prime): a^(-1) ≡ a^(MOD-2) (mod MOD)
        invFact[top] = modPow(fact[top], MOD - 2, MOD);
        
        // Step 3: walk backwards to get all other invFact[i] in O(1) each,
        // using the identity invFact[i] = invFact[i+1] * (i+1) mod MOD
        // (avoids calling modPow repeatedly — much faster)
        for (int i = top - 1; i >= 0; i--) {
            invFact[i] = (invFact[i + 1] * (i + 1)) % MOD;
        }
        
        // Step 4: C(top, bottom) = top! / (bottom! * (top - bottom)!)
        //        = fact[top] * invFact[bottom] * invFact[top - bottom] mod MOD
        return fact[top] * invFact[bottom] % MOD * invFact[top - bottom] % MOD;
    }
    
    // Fast modular exponentiation (binary exponentiation): computes base^exp mod mod in O(log exp)
    private long modPow(long base, long exp, long mod) {
        long result = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) {          // if current bit of exp is 1, multiply into result
                result = (result * base) % mod;
            }
            base = (base * base) % mod;    // square the base for the next bit
            exp >>= 1;                     // shift to process the next bit
        }
        return result;
    }
}
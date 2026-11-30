class Solution {
    private static final int MOD = 1_000_000_007;

    public int numPrimeArrangements(int n) {
        int primeCount = 0;

        // 1 se n tak kitne primes hain count karo
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                primeCount++;
            }
        }

        int nonPrimeCount = n - primeCount;

        // (primeCount! * nonPrimeCount!) % MOD
        long ans = (factorial(primeCount) * factorial(nonPrimeCount)) % MOD;
        return (int) ans;
    }

    // Check karne ke liye ki number prime hai ya nahi
    private boolean isPrime(int num) {
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Overflow avoid karne ke liye har step par % MOD lagao
    private long factorial(int num) {
        long res = 1;
        for (int i = 2; i <= num; i++) {
            res = (res * i) % MOD;
        }
        return res;
    }
}
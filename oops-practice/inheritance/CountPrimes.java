/** LeetCode 204 - Count Primes, using the Sieve of Eratosthenes. */
public class CountPrimes {
    public int countPrimes(int n) {
        boolean[] composite = new boolean[n];
        int count = 0;
        for (int number = 2; number < n; number++) {
            if (composite[number]) continue;
            count++;
            if ((long) number * number < n)
                for (int multiple = number * number; multiple < n; multiple += number) composite[multiple] = true;
        }
        return count;
    }
}

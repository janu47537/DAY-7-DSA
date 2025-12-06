import java.util.*;
public class FactorialUsingDynamic {
    static long[] memo;

    public static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        if (memo[n] != -1) {
            return memo[n];
        }
        memo[n] = n * factorial(n - 1);
        return memo[n];
    }

    public static void main(String[] args) {
        int n = 3;
        memo = new long[n + 1];
        Arrays.fill(memo, -1);
        System.out.println(factorial(n));
    }
}

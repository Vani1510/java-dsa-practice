class Solution {

    public static int fibonacciFunc(int[] dp, int n) {
        // base condition 
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        // logic 
        if (dp[n] != -1) {
            return dp[n];
        }
        int ans = fibonacciFunc(dp, n - 1) + fibonacciFunc(dp, n - 2);
        return dp[n] = ans;
    }

    public int fib(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return fibonacciFunc(dp, n);
    }
}
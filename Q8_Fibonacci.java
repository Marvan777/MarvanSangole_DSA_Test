public class Q8_Fibonacci {
    public static void main(String[] args) {
        int n = 5;
        
        // Array for the sequence
        int[] dp = new int[n + 1];
        
       // base cases
        dp[0] = 0;
        dp[1] = 1;
        
        // table
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        
        // Result
        System.out.println("The " + n + "th Fibonacci number is: " + dp[n]);
    }
}
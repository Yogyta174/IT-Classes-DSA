import java.util.*;

public class DeliveryDrone {

    static final int MOD = 1000000007;

    public static int countWays(int n, int[] blocked) {

        boolean[] noFly = new boolean[n + 1];

        for (int point : blocked) {
            noFly[point] = true;
        }

        int[] dp = new int[n + 1];

        dp[0] = 1;

        for (int i = 1; i <= n; i++) {

            if (noFly[i]) {
                dp[i] = 0;
            } else {

                dp[i] = dp[i - 1];

                if (i >= 2) {
                    dp[i] = (dp[i] + dp[i - 2]) % MOD;
                }

                if (i >= 3) {
                    dp[i] = (dp[i] + dp[i - 3]) % MOD;
                }
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {

        int n = 6;
        int[] blocked = {2, 5};

        System.out.println("Total routes: " +
                countWays(n, blocked));
    }
}
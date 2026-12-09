import java.util.*;

public class EmergencyEvacuation {

    static final int MOD = 1000000007;

    public static int countWays(int n, int[] blocked) {

        boolean[] isBlocked = new boolean[n + 1];

        for (int floor : blocked) {
            isBlocked[floor] = true;
        }

        int[] dp = new int[n + 1];

        dp[0] = 1;

        for (int i = 1; i <= n; i++) {

            if (isBlocked[i]) {
                dp[i] = 0;
            } else {
                dp[i] = dp[i - 1];

                if (i >= 2) {
                    dp[i] = (dp[i] + dp[i - 2]) % MOD;
                }
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {

        int n = 6;
        int[] blocked = {2, 4};

        System.out.println("Total ways: " +
                countWays(n, blocked));
    }
}
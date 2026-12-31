import java.util.Arrays;

class Solution {
    public int minimizeCost(int k, int stones[]) {
        int n = stones.length;
        int[] dp = new int[n];
        Arrays.fill(dp, Integer.MAX_VALUE);

        // Starting stone costs 0
        dp[0] = 0;

        for (int i = 1; i < n; i++) {
            // Check up to k previous stones
            for (int j = 1; j <= k && i - j >= 0; j++) {
                int cost = dp[i - j] + Math.abs(stones[i] - stones[i - j]);
                dp[i] = Math.min(dp[i], cost);
            }
        }

        return dp[n - 1];
    }
}
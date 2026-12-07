class Solution {
    public int coinChange(int[] coins, int amount) {
        int[][] dp = new int[coins.length + 1][amount + 1];
        int INF = amount + 1;
        for (int[] row : dp) {
            Arrays.fill(row, INF);
            row[0] = 0;
        }

        for(int i = 1; i <= coins.length; i++) {
            int coin = coins[i - 1];
            for(int j = 1; j <= amount; j++) {
                dp[i][j] = dp[i - 1][j];
                if(j >= coin)
                    dp[i][j] = Math.min(dp[i][j], dp[i][j - coin] + 1);
            }
        }
        return dp[coins.length][amount] <= amount ? dp[coins.length][amount] : -1;
    }
}
class Solution {
    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        if (desiredTotal <= 0) {
            return true;
        }

        int sum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;

        if (sum < desiredTotal) {
            return false;
        }

        Boolean[] dp = new Boolean[1 << maxChoosableInteger];

        return dfs(maxChoosableInteger, desiredTotal, 0, dp);
    }

    private boolean dfs(int max, int remaining, int mask, Boolean[] dp) {
        if (dp[mask] != null) {
            return dp[mask];
        }

        for (int i = 1; i <= max; i++) {
            int bit = 1 << (i - 1);

            if ((mask & bit) == 0) {
                if (i >= remaining ||
                    !dfs(max, remaining - i, mask | bit, dp)) {
                    return dp[mask] = true;
                }
            }
        }

        return dp[mask] = false;
    }
}
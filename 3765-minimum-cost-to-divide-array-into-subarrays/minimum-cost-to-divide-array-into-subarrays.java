class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pre = new long[n + 1];
        long[] suffix = new long[n + 1];
        long[] dp = new long[n + 1];

        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }

        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + cost[i];
        }

        for (int i = n - 1; i >= 0; i--) {
            dp[i] = Long.MAX_VALUE;

            for (int j = i; j < n; j++) {
                long curr = pre[j + 1] * (suffix[i] - suffix[j + 1])
                            + (long) k * suffix[i];

                dp[i] = Math.min(dp[i], curr + dp[j + 1]);
            }
        }

        return dp[0];
    }
}
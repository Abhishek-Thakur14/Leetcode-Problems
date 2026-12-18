class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pn = new long[n + 1]; // prefix sums of nums
        long[] pc = new long[n + 1]; // prefix sums of cost
        for (int i = 0; i < n; i++) {
            pn[i + 1] = pn[i] + nums[i];
            pc[i + 1] = pc[i] + cost[i];
        }
        long[] dp = new long[n + 1]; // dp[j]: best cost for the first j elements
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        for (int j = 1; j <= n; j++) {
            for (int i = 0; i < j; i++) {
                dp[j] = Math.min(dp[j], dp[i] + pn[j] * (pc[j] - pc[i]) + (long) k * (pc[n] - pc[i]));
            }
        }
        return dp[n];
    }
}
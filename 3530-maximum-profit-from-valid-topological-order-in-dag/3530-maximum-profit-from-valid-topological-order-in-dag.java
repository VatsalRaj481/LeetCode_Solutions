class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prerequisites = new int[n];

        // Build prerequisite masks
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= (1 << u);
        }

        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];

        Arrays.fill(dp, Integer.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {

                // Already processed
                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((prerequisites[v] & mask) != prerequisites[v]) {
                    continue;
                }

                int newMask = mask | (1 << v);

                int newProfit = dp[mask] + score[v] * position;

                dp[newMask] = Math.max(
                    dp[newMask],
                    newProfit
                );
            }
        }

        return dp[totalMasks - 1];
    }
}

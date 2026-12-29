class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pred = new int[n];
        for (int[] e : edges) {
            pred[e[1]] |= 1 << e[0];
        }

        int total = 1 << n;
        int[] dp = new int[total];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] < 0) continue;

            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                int bit = 1 << v;
                if ((mask & bit) != 0) continue;
                if ((pred[v] & mask) != pred[v]) continue;

                int next = mask | bit;
                int profit = dp[mask] + score[v] * pos;
                if (profit > dp[next]) {
                    dp[next] = profit;
                }
            }
        }

        return dp[total - 1];
    }
}
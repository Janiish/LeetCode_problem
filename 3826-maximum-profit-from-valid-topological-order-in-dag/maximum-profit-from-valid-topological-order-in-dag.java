import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        if (edges.length == 0) {
            Arrays.sort(score);
            int total = 0;
            for (int i = 0; i < n; i++) {
                total += score[i] * (i + 1);
            }
            return total;
        }

        int[] need = new int[n];
        for (int[] e : edges) {
            need[e[1]] |= (1 << e[0]);
        }

        int full = 1 << n;
        int[] dp = new int[full];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] == -1) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) == 0 && (mask & need[v]) == need[v]) {
                    int next = mask | (1 << v);
                    int candidate = dp[mask] + score[v] * pos;
                    if (candidate > dp[next]) {
                        dp[next] = candidate;
                    }
                }
            }
        }

        return dp[full - 1];
    }
}
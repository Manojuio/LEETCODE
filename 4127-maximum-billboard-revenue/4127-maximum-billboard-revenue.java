class Solution {
    
    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
       Long[][][] dp = new Long[positions.length][2][2];
        return f(0, 0, 0, positions, revenue, gap, boost,dp);
    }

    private long f(int i, int used, int p,
                   int[] positions, int[] revenue, int gap, int boost,Long[][][]dp) {
        if (i >= positions.length) {
            return 0;
        }
        if(dp[i][used][p]!=null) return dp[i][used][p];

        long ans = f(i + 1, used, p, positions, revenue, gap, boost,dp);

        // 2. Pick Normal at i (next billboard is Normal -> jump gap, set p = 1)
        int next1 = nextIdx(positions, i, gap);
        ans = Math.max(ans, revenue[i] + f(next1, used, 1, positions, revenue, gap, boost,dp));

        // 3. Pick Normal at i (clear 2*gap so next billboard CAN be Digital -> set p = 0)
        if (used == 0) {
            int next2 = nextIdx(positions, i, 2L * gap);
            ans = Math.max(ans, revenue[i] + f(next2, used, 0, positions, revenue, gap, boost,dp));
        }

        // 4. Pick Digital at i (allowed only if used == 0 AND p == 0)
        if (used == 0 && p == 0) {
            int next2 = nextIdx(positions, i, 2L * gap);
            ans = Math.max(ans, (long) revenue[i] * boost + f(next2, 1, 0, positions, revenue, gap, boost,dp));
        }

        return dp[i][used][p]= ans;
    }

    // Binary search: smallest index > i where positions[idx] >= positions[i] + dist
    private int nextIdx(int[] positions, int i, long dist) {
        int low = i + 1, high = positions.length;
        long target = (long) positions[i] + dist;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (positions[mid] >= target) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}
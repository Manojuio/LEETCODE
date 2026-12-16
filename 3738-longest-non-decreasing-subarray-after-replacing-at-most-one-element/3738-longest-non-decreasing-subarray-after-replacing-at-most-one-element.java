class Solution {
    int n;
    int[] nums;
    int[][][] dp;

    public int longestSubarray(int[] nums) {
        n = nums.length;
        this.nums = nums;
        dp = new int[n][3][2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 2; k++) {
                    dp[i][j][k] = 0;
                }
            }
        }
        int ans = 1;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, 1 + f(i + 1, 0, 0));
            if (i + 1 < n) {
                ans = Math.max(ans, 1 + f(i + 1, 2, 1));
            }
        }
        return ans;
    }

    public int f(int i, int p, int t) {
        if (i == n)
            return 0;
        if (dp[i][p][t] != 0)
            return dp[i][p][t];
        boolean canKeep = (p == 2) || (p == 0 && nums[i] >= nums[i - 1]) || (p == 1 && nums[i] >= nums[i - 2]);
        int best = 0;
        if(canKeep){
            best = Math.max(best, 1 + f(i + 1, 0, t));
        }
        
        if (t == 0) {

            best = Math.max(best, 1 + f(i + 1, 1, 1));

        }

        return dp[i][p][t] = best;
    }
}
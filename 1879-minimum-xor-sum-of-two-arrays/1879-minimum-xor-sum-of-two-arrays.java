class Solution {
    int[] nums1;
    int[] nums2;
    int ans = Integer.MAX_VALUE;
    int[] dp;

    public int minimumXORSum(int[] nums1, int[] nums2) {
        this.nums1 = nums1;
        this.nums2 = nums2;
        int mask = 0;
        dp = new int[1<<nums2.length];
        Arrays.fill(dp,-1);
        return f(0, mask);
    }

    public int f(int i, int m) {
        if (i == nums2.length)
            return 0;
        if(dp[m]!=-1) return dp[m];

        int cost = Integer.MAX_VALUE;
        for (int j = 0; j < nums2.length; j++) {
            if ((m & (1 << j)) == 0) {
                if((m &(1<<j))==0){

                int c = (nums1[i] ^ nums2[j]) + f(i + 1, m | (1<<j));
                cost = Math.min(c, cost);
                }
                
            }
        }

        return dp[m]=cost;
    }
}
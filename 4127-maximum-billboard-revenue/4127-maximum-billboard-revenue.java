class Solution {
    int[] positions;
    int[] revenue;
    int gap ;
    int boost;
    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        this.positions=positions;
        this.revenue=revenue;
        this.gap=gap;
        this.boost=boost;
       Long[][][] dp = new Long[positions.length][2][2];
        return f(0, 0, 0,dp);
    }

    public long f(int i,int u,int p,Long[][][]dp){
        if(i>=positions.length) return 0;
        if(dp[i][u][p]!=null)return dp[i][u][p];
        long ans =f(i+1,u,p,dp);
        int n1 = nextIdx(i,gap);
        ans = Math.max(ans,revenue[i]+f(n1,u,1,dp));
        if(u==0){
            int n2 = nextIdx(i,2L*gap);
            ans = Math.max(ans,revenue[i]+f(n2,u,0,dp));
        }
       if(u==0 && p==0){
            int n2 = nextIdx(i,2L*gap);
            ans = Math.max(ans,(long)boost*revenue[i]+f(n2,1,0,dp));
        }
        return dp[i][u][p]=ans;
    }
    

    // Binary search: smallest index > i where positions[idx] >= positions[i] + dist
    private int nextIdx( int i, long dist) {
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